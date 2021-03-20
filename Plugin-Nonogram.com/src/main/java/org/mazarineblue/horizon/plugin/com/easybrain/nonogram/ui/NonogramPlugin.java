package org.mazarineblue.horizon.plugin.com.easybrain.nonogram.ui;

import org.mazarineblue.horizon.lib.grid.*;
import org.mazarineblue.horizon.lib.instruction.*;
import org.mazarineblue.horizon.lib.plugins.*;
import org.mazarineblue.horizon.lib.screenshot.*;
import org.mazarineblue.horizon.plugin.com.easybrain.nonogram.application.*;
import org.mazarineblue.horizon.plugin.com.easybrain.nonogram.entities.*;

public class NonogramPlugin extends AbstractPlugin {
    @Override
    public String name() {
        return "Monogram";
    }

    @Override
    public Instruction[] analyse(Screenshot screenshot) {
        Screen screen = new Screen1280x720(screenshot);
        if (!screen.isGame())
            return new Instruction[0];
        ScreenGrid screenGird = screen.grid();
        Grid<NonogramHeader, NonogramCell> grid = setupGrid(screenGird);
        Grid<NonogramHeader, NonogramCell> solved = findSolution(screenGird, grid);
        return screenGird.instructionsFor(solved);
    }

    private Grid<NonogramHeader, NonogramCell> setupGrid(ScreenGrid screen) {
        return new NonogramGrid(screen.gridSize())
                .setColumnHeaders(NonogramHeader.toHeader(screen.gridColumnHeaders()))
                .setRowHeaders(NonogramHeader.toHeader(screen.gridRowHeaders()));
    }

    private Grid<NonogramHeader, NonogramCell> findSolution(ScreenGrid screen, Grid<NonogramHeader, NonogramCell> grid) {
        return new NonogramSolver(grid).solve();
    }
}
