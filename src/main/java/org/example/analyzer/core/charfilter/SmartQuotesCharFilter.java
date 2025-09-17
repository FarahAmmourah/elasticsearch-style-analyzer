package org.example.analyzer.core.charfilter;

public class SmartQuotesCharFilter implements CharFilter {
    @Override
    public String apply(String input) {
        return input.replace("’", "'").replace("‘", "'")
                .replace("“", "\"").replace("”", "\"");
    }
}
