package org.mazarineblue.horizon.server.application;

import org.junit.jupiter.api.*;
import org.mazarineblue.horizon.server.application.exceptions.*;
import org.mazarineblue.horizon.server.application.ports.*;
import org.mazarineblue.horizon.server.application.util.*;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName ("A connection protocol")
public class ConnectionProtocolTest {
    @Nested
    @DisplayName ("that receives a unrecognized request")
    public class UnrecognizedRequest {
        @Test
        @DisplayName ("passes a exception to the callback")
        public void passesCommandNotFoundException() {
            CallbackSpy callback = new CallbackSpy();
            Connection connection = new ConnectionStub("");
            UserInterfaceSpy userInterface = new UserInterfaceSpy();
            new ConnectionProtocol(callback, new HashMap<>(), connection, userInterface).execute();

            assertTrue(userInterface.isConnected());
            assertTrue(userInterface.isDisconnected());
            assertTrue(callback.isDone());
            assertEquals(CommandNotFoundException.class, callback.getException().getClass());
        }
    }

    @Nested
    @DisplayName ("that receives a recognized request")
    public class RecognizedRequest {
        String request = "recognized request";

        @Test
        @DisplayName ("connects to an user interface before the command is executed")
        public void connectsBeforeCommandExecuted() {
            CommandSpy command = new CommandSpy();
            UserInterfaceSpy userInterface = new UserInterfaceSpy();
            new ConnectionProtocol(
                    new CallbackDummy(),
                    mapCommand(request, command),
                    new ConnectionStub(request),
                    userInterface).execute();
            assertTrue(userInterface.connected().isBefore(command.time()));
        }

        @Test
        @DisplayName ("disconnects from an user interface after the command is executed")
        public void disconnectsAfterCommandExecuted() {
            UserInterfaceSpy userInterface = new UserInterfaceSpy();
            CommandSpy command = new CommandSpy();
            new ConnectionProtocol(
                    new CallbackDummy(),
                    mapCommand(request, command),
                    new ConnectionStub(request),
                    userInterface).execute();
            assertTrue(userInterface.disconnected().isAfter(command.time()));
        }

        @Test
        @DisplayName ("call done on the callback after the command executed")
        public void doneCalledAfterCommandExecuted() {
            CallbackSpy callback = new CallbackSpy();
            CommandSpy command = new CommandSpy();
            new ConnectionProtocol(
                    callback,
                    mapCommand(request, command),
                    new ConnectionStub(request),
                    new UserInterfaceSpy()).execute();
            assertTrue(callback.time().isAfter(command.time()));
        }

        @Test
        @DisplayName ("passes the exception to the callback thrown by the command")
        public void exceptionPassed() {
            CallbackSpy callback = new CallbackSpy();
            new ConnectionProtocol(
                    callback,
                    mapCommand(request, new CommandThrowsExceptionStub()),
                    new ConnectionStub(request),
                    new UserInterfaceSpy()).execute();
            assertFalse(callback.isDone());
            assertEquals(RuntimeException.class, callback.getException().getClass());
        }

        private HashMap<String, Command> mapCommand(String request, Command command) {
            HashMap<String, Command> map = new HashMap<>();
            Command sleepCommand = new CompoundCommand(new SleepCommand(1), command, new SleepCommand(1));
            map.put(request, sleepCommand);
            return map;
        }
    }

}
