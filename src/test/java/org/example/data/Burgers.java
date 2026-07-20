package org.example.data;

import java.util.List;
import java.util.stream.Stream;

public final class Burgers {

    public static final List<String> ALL = List.of(
            "whiskeymaster",
            "whiskeymasterdouble",
            "veggiewhiskeymaster",
            "veggiewhiskeymasterdouble",
            "barbecuemaster",
            "barbecuemasterdouble",
            "veggiebarbecuemaster",
            "veggiebarbecuemasterdouble"
    );

    private Burgers() {
    }

    public static Stream<String> stream() {
        return ALL.stream();
    }
}
