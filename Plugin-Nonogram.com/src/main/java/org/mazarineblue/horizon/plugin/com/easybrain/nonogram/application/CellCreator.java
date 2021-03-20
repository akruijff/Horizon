package org.mazarineblue.horizon.plugin.com.easybrain.nonogram.application;

public interface CellCreator<C, T> {
    C create(T type);
}
