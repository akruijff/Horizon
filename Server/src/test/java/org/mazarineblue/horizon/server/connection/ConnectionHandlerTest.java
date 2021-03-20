package org.mazarineblue.horizon.server.connection;

import org.junit.jupiter.api.*;
import org.mazarineblue.horizon.library.core.*;
import org.mazarineblue.horizon.library.instruction.*;

import javax.imageio.*;
import java.awt.image.*;
import java.io.*;
import java.net.*;
import java.nio.charset.*;
import java.time.*;

import static org.awaitility.Awaitility.*;
import static org.junit.jupiter.api.Assertions.*;

@Timeout (10_000)
@DisplayName ("A connection handler")
public class ConnectionHandlerTest {
    private static final int PORT = 4444;

    private ServerSocket server;
    private Socket serverSideSocket;
    private Socket clientSideSocket;
    private ConnectionHandler handler;
    private LocalDateTime startDateTime;

    @BeforeEach
    public void setup() throws IOException {
        startDateTime = LocalDateTime.now();
        server = new ServerSocket(PORT);
        Thread thread = new Thread(this::setupHandler);
        thread.setUncaughtExceptionHandler((t, e) -> throwException(e));
        thread.start();
        clientSideSocket = new Socket("localhost", PORT);
        await().until(() -> handler != null);
    }

    private void setupHandler() {
        try {
            serverSideSocket = server.accept();
            handler = new ConnectionHandler(serverSideSocket);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void throwException(Throwable e) {
        throw (RuntimeException) e;
    }

    @AfterEach
    public void teardown() {
        server = closeServerSocket(server);
        serverSideSocket = closeSocket(serverSideSocket);
        clientSideSocket = closeSocket(clientSideSocket);
        server = null;
        serverSideSocket = clientSideSocket = null;
        handler = null;
        startDateTime = null;
    }

    @SuppressWarnings ("SameReturnValue")
    private ServerSocket closeServerSocket(ServerSocket socket) {
        try {
            if (socket != null)
                socket.close();
        } catch (IOException e) {
            // Nothing to do here
        }
        return null;
    }

    @SuppressWarnings ("SameReturnValue")
    private Socket closeSocket(Socket socket) {
        try {
            if (socket != null)
                socket.close();
        } catch (IOException e) {
            // Nothing to do here
        }
        return null;
    }

    @Nested
    @DisplayName ("upon connection")
    public class UponConnection {
        @Test
        @DisplayName ("receives the hostname and port")
        public void receiveHostnameAndPort() {
            String name = handler.clientName();
            String[] split = name.split(":");
            assertEquals(2, split.length);
            assertEquals("127.0.0.1", split[0]);
            assertEquals(Integer.toString(serverSideSocket.getPort()), split[1]);
        }

        @Test
        @DisplayName ("receives connection time")
        public void receiveConnectionTime() {
            assertFalse(handler.creationTime().isBefore(startDateTime));
        }
    }

    @Nested
    @DisplayName ("that receives")
    public class Receives {
        @Nested
        @DisplayName ("a line of text")
        public class LineOfText {
            @Test
            @DisplayName ("returns the line")
            public void line() throws IOException {
                String expected = "A line of text.";
                writeFromClientSide(expected);
                assertEquals(expected, handler.receiveLine());
            }

            private void writeFromClientSide(String line) throws IOException {
                StringOutputStream out = new StringOutputStream(clientSideSocket.getOutputStream(), StandardCharsets.US_ASCII);
                out.write(line);
                out.flush();
            }
        }

        @Nested
        @DisplayName ("a screenshot")
        public class Screenshot {
            @Test
            @DisplayName ("throws and exception if the screenshot has a negative size")
            public void negativeSize() {
                assertThrows(IOException.class, () -> {
                    writeInt(-1);
                    clientSideSocket.getOutputStream().write(new byte[]{1, 2});
                    handler.receiveScreenshot();
                });
            }

            @Test
            @DisplayName ("throws and exception if the screenshot has a zero size")
            public void zeroSize() {
                assertThrows(IOException.class, () -> {
                    writeInt(0);
                    clientSideSocket.getOutputStream().write(new byte[]{1, 2});
                    handler.receiveScreenshot();
                });
            }

            @Test
            @DisplayName ("returns a screenshot if the type is bmp")
            public void bmp() throws IOException {
                String format = "bmp";
                Color[] expected = new Color[]{Color.RED, Color.GREEN, Color.BLUE};
                BufferedImage image = createImage(BufferedImage.TYPE_INT_RGB, expected);
                byte[] arr = convertImage(image, format);
                writeArray(arr);
                assertImage(handler.receiveScreenshot(), expected);
            }

            @Test
            @DisplayName ("returns a screenshot if the type is tif")
            public void tif() throws IOException {
                String format = "tif";
                Color[] expected = new Color[]{Color.RED, Color.GREEN, Color.BLUE};
                BufferedImage image = createImage(BufferedImage.TYPE_INT_ARGB, expected);
                byte[] arr = convertImage(image, format);
                writeArray(arr);
                assertImage(handler.receiveScreenshot(), expected);
            }

            @Test
            @DisplayName ("returns a screenshot if the type is tiff")
            public void tiff() throws IOException {
                String format = "tiff";
                Color[] expected = new Color[]{Color.RED, Color.GREEN, Color.BLUE};
                BufferedImage image = createImage(BufferedImage.TYPE_INT_ARGB, expected);
                byte[] arr = convertImage(image, format);
                writeArray(arr);
                assertImage(handler.receiveScreenshot(), expected);
            }

            @Test
            @Disabled ("The pixels of the image different before and after the transmission")
            @DisplayName ("returns a screenshot if the type is gif")
            public void gif() throws IOException {
                String format = "gif";
                Color[] expected = new Color[]{Color.RED, Color.GREEN, Color.BLUE};
                BufferedImage image = createImage(BufferedImage.TYPE_INT_RGB, expected);
                byte[] arr = convertImage(image, format);
                writeArray(arr);
                assertImage(handler.receiveScreenshot(), expected);
            }

            @Test
            @DisplayName ("returns a screenshot if the type is png")
            public void png() throws IOException {
                String format = "png";
                Color[] expected = new Color[]{Color.RED, Color.GREEN, Color.BLUE};
                BufferedImage image = createImage(BufferedImage.TYPE_INT_ARGB, expected);
                byte[] arr = convertImage(image, format);
                writeArray(arr);
                assertImage(handler.receiveScreenshot(), expected);
            }

            @Test
            @Disabled ("ImageIO.write does not write the wbmp format to the stream")
            @DisplayName ("returns a screenshot if the type is wbmp")
            public void wbmp() throws IOException {
                String format = "wbmp";
                Color[] expected = new Color[]{Color.RED, Color.GREEN, Color.BLUE};
                BufferedImage image = createImage(BufferedImage.TYPE_INT_RGB, expected);
                byte[] arr = convertImage(image, format);
                writeArray(arr);
                assertImage(handler.receiveScreenshot(), expected);
            }

            private BufferedImage createImage(int imageType, Color... colors) {
                BufferedImage image = new BufferedImage(1, colors.length, imageType);
                for (int i = 0; i < colors.length; ++i)
                    image.setRGB(0, i, colors[i].getRGB());
                return image;
            }

            private byte[] convertImage(BufferedImage image, String format) throws IOException {
                ByteArrayOutputStream stream = new ByteArrayOutputStream();
                ImageIO.write(image, format, stream);
                stream.flush();
                byte[] arr = stream.toByteArray();
                stream.close();
                assertNotEquals(0, arr.length);
                return arr;
            }

            private void writeArray(byte[] expected) throws IOException {
                writeInt(expected.length);
                clientSideSocket.getOutputStream().write(expected);
            }

            private void writeInt(int n) throws IOException {
                clientSideSocket.getOutputStream().write((n >> 24) & 0xFF);
                clientSideSocket.getOutputStream().write((n >> 16) & 0xFF);
                clientSideSocket.getOutputStream().write((n >> 8) & 0xFF);
                clientSideSocket.getOutputStream().write(n & 0xFF);
                clientSideSocket.getOutputStream().flush();
            }

            private void assertImage(BufferedImage image, Color... colors) {
                assertEquals(1, image.getWidth());
                assertEquals(colors.length, image.getHeight());
                for (int i = 0, n = colors.length; i < n; ++i) {
                    int expected = colors[i].getRGB();
                    int actual = image.getRGB(0, i);
                    assertEquals(red(expected), red(actual));
                    assertEquals(green(expected), green(actual));
                    assertEquals(blue(expected), blue(actual));
                }
            }

            private long red(int rgb) {
                return (rgb >> 16) & 0xFF;
            }

            private long green(int rgb) {
                return (rgb >> 8) & 0xFF;
            }

            private long blue(int rgb) {
                return (rgb) & 0xFF;
            }
        }
    }

    @Nested
    @DisplayName ("that sends")
    public class Sends {
        @Nested
        @DisplayName ("instructions")
        public class Instructions {
            @Test
            @DisplayName ("is received by the client as strings")
            public void instructions() throws IOException {
                Instruction[] input = new Instruction[]{Instruction.noop(), Instruction.noop()};
                String[] expected = {"noop", "noop"};
                handler.send(input);
                assertArrayEquals(expected, readLinesFromClientSide());
            }
        }

        @Nested
        @DisplayName ("lines")
        public class Lines {
            @Test
            @DisplayName ("is received by the client as strings")
            public void lines() throws IOException {
                String[] expected = {"an", "array", "of", "lines"};
                handler.send(expected);
                assertArrayEquals(expected, readLinesFromClientSide());
            }
        }

        private String[] readLinesFromClientSide() throws IOException {
            String[] arr = new String[readInt()];
            for (int i = 0; i < arr.length; ++i)
                arr[i] = readLine();
            return arr;
        }

        private int readInt() throws IOException {
            return (clientSideSocket.getInputStream().read() << 24)
                    + (clientSideSocket.getInputStream().read() << 16)
                    + (clientSideSocket.getInputStream().read() << 8)
                    + clientSideSocket.getInputStream().read();
        }

        private String readLine() throws IOException {
            StringInputStream in = new StringInputStream(clientSideSocket.getInputStream(), StandardCharsets.US_ASCII, 1);
            return in.readLine();
        }
    }
}
