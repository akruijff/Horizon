package org.mazarineblue.horizon.client.windows.ui.main;

import javax.swing.*;
import java.util.*;

class ExternalMutableComboBoxModel<E> extends AbstractListModel<E> implements ComboBoxModel<E> {
    private E[] content;
    private Object selected;

    public ExternalMutableComboBoxModel(E... arr) {
        this.content = Arrays.copyOf(arr, arr.length);
        this.selected = null;
    }

    public void set(E[] arr) {
        set(arr, false);
    }

    public final void set(E[] arr, boolean sorted) {
        this.content = Arrays.copyOf(arr, arr.length);
        selected = isSelectedElementInArray(arr, sorted) ? selected : null;
        fireContentsChanged(this, -1, -1);
    }

    private boolean isSelectedElementInArray(E[] arr, boolean sorted) {
        return sorted
                ? Arrays.binarySearch(arr, selected) >= 0
                : Arrays.stream(arr).anyMatch(e -> e.equals(selected));
    }

    @Override
    public void setSelectedItem(Object item) {
        this.selected = item;
    }

    @Override
    public Object getSelectedItem() {
        return selected;
    }

    @Override
    public int getSize() {
        return content.length;
    }

    @Override
    public E getElementAt(int index) {
        return content[index];
    }
}
