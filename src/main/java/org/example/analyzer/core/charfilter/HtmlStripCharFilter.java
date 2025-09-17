package org.example.analyzer.core.charfilter;

public class HtmlStripCharFilter implements CharFilter {
    @Override
    public String apply(String input) {
        return input.replaceAll("<[^>]+>", " ");
    }
}
