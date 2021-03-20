package org.mazarineblue.horizon.test.convertor;

import org.junit.jupiter.api.extension.*;
import org.junit.jupiter.params.aggregator.*;

import java.util.*;
import java.util.function.*;

public class TypeArgumentsAggregator implements ArgumentsAggregator {
    private static int index = -1;
    private static Map<Class, Function<ArgumentsAccessor, Object>> map = new HashMap<>();
    {
        map.put(Byte.class, a -> a.getBoolean(nextIndex()));
        map.put(byte.class, a -> a.getBoolean(nextIndex()));
        map.put(Character.class, a -> a.getCharacter(nextIndex()));
        map.put(char.class, a -> a.getCharacter(nextIndex()));
        map.put(Short.class, a -> a.getShort(nextIndex()));
        map.put(short.class, a -> a.getShort(nextIndex()));
        map.put(Integer.class, a -> a.getInteger(nextIndex()));
        map.put(int.class, a -> a.getInteger(nextIndex()));
        map.put(Long.class, a -> a.getLong(nextIndex()));
        map.put(long.class, a -> a.getLong(nextIndex()));
        map.put(Float.class, a -> a.getFloat(nextIndex()));
        map.put(float.class, a -> a.getFloat(nextIndex()));
        map.put(Double.class, a -> a.getDouble(nextIndex()));
        map.put(double.class, a -> a.getDouble(nextIndex()));
        map.put(String.class, a -> a.getString(nextIndex()));
    }

    public static Function<ArgumentsAccessor, Object> put(Class type, Function<ArgumentsAccessor, Object> func) {
        return map.put(type, func);
    }

    public static void reset() {
        index = -1;
    }

    public static int nextIndex() {
        return ++index;
    }

    public static <T> T get(ArgumentsAccessor accessor, Class<T> type) {
        return type.cast(map.get(type).apply(accessor));
    }

    @Override
    public Object aggregateArguments(ArgumentsAccessor accessor, ParameterContext context)
            throws ArgumentsAggregationException {
        Class<?> type = context.getParameter().getType();
        if (map.containsKey(type))
            return map.get(type).apply(accessor);
        throw new UnsupportedOperationException();
    }
}
