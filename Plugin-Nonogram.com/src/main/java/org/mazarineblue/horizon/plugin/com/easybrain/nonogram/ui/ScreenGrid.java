package org.mazarineblue.horizon.plugin.com.easybrain.nonogram.ui;

import org.mazarineblue.horizon.lib.grid.*;
import org.mazarineblue.horizon.lib.instruction.*;
import org.mazarineblue.horizon.plugin.com.easybrain.nonogram.entities.*;

public interface ScreenGrid {
    int gridSize();
    int[][] gridColumnHeaders();
    int[][] gridRowHeaders();
    Instruction[] instructionsFor(Grid<NonogramHeader, NonogramCell> grid);
}
