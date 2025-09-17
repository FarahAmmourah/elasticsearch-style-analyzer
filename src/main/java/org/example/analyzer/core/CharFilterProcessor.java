package org.example.analyzer.core;

import org.example.analyzer.enums.CharFilterType;

public class CharFilterProcessor {
    public String applyCharFilter(CharFilterType type, String input) {
        switch (type) {
            case HTML_STRIP:
                return input.replaceAll("<[^>]+>", " ");
            case MAPPING_SMART_QUOTES:
                return input
                        .replace("’", "'").replace("‘", "'")
                        .replace("‛", "'").replace("ʼ", "'")
                        .replace("`", "'").replace("´", "'")
                        .replace("ʹ", "'").replace("ʽ", "'")
                        .replace("“", "\"").replace("”", "\"");
            case NORMALIZE_DASHES:
                return input.replaceAll("[–—]", "-");
            default:
                return input;
        }
    }
}
