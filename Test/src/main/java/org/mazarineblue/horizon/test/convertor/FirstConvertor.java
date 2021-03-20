package org.mazarineblue.horizon.test.convertor;

import org.junit.jupiter.params.aggregator.*;

import java.lang.annotation.*;

@Retention (RetentionPolicy.RUNTIME)
@Target (ElementType.PARAMETER)
@AggregateWith (FirstTypeArgumentsAggregator.class)
public @interface FirstConvertor {
}
