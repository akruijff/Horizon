package org.mazarineblue.horizon.test.convertor;

import org.junit.jupiter.api.extension.*;
import org.junit.jupiter.params.aggregator.*;

public class FirstTypeArgumentsAggregator extends TypeArgumentsAggregator implements ArgumentsAggregator {
    @Override
    public Object aggregateArguments(ArgumentsAccessor accessor, ParameterContext context) throws ArgumentsAggregationException {
        TypeArgumentsAggregator.reset();
        return super.aggregateArguments(accessor, context);
    }
}
