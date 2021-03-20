package org.mazarineblue.horizon.lib.grid.util;

import org.mazarineblue.horizon.lib.grid.*;

public class TestHeader extends AbstractGridObject implements Header {
    public TestHeader() {
        this("");
    }

    public TestHeader(String... str) {
        super(str);
    }

    @Override
    public int length() {
        return str.length;
    }

    @Override
    public String toString(int index) {
        return index >= 0 && index < str.length ? str[index] : "";
    }
}
