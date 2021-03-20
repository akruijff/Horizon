package org.mazarineblue.horizon.plugin.com.easybrain.nonogram.entities;

import org.mazarineblue.horizon.lib.grid.*;

public class NonogramGrid extends GridImpl<NonogramHeader, NonogramCell> {
    public NonogramGrid(int size) {
        super(size, size, new NonogramHeader(0), NonogramCell.create());
    }
}


