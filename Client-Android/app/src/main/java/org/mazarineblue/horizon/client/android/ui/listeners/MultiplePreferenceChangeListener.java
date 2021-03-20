package org.mazarineblue.horizon.client.android.ui.listeners;

import androidx.preference.*;

public class MultiplePreferenceChangeListener implements Preference.OnPreferenceChangeListener {
    private final Operator operator;
    private final Preference.OnPreferenceChangeListener[] arr;

    public MultiplePreferenceChangeListener(Operator operator, Preference.OnPreferenceChangeListener... list) {
        this.operator = operator;
        this.arr = list;
    }

    @Override
    @SuppressWarnings("SimplifiableConditionalExpression")
    public boolean onPreferenceChange(Preference preference, Object newValue) {
        return arr.length == 0 ? false
                : arr.length == 1 ? arr[0].onPreferenceChange(preference, newValue)
                : processList(preference, newValue);
    }

    private boolean processList(Preference preference, Object newValue) {
        for (Preference.OnPreferenceChangeListener listener : arr) {
            boolean flag = listener.onPreferenceChange(preference, newValue);
            if (!operator.stop(flag))
                return flag;
        }
        return operator.defaultValue();
    }

    interface Operator {
        boolean stop(boolean flag);
        boolean defaultValue();
    }

    public static class ChangeWhenAllTrue implements Operator {
        @Override
        @SuppressWarnings("PointlessBooleanExpression")
        public boolean stop(boolean flag) {
            return flag == false;
        }

        @Override
        public boolean defaultValue() {
            return true;
        }
    }
}
