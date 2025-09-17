package org.example.analyzer.core.charfilter;

import org.example.analyzer.enums.CharFilterType;

public class CharFilterFactory {
    public static CharFilter getFilter(CharFilterType type) {
        return switch (type) {
            case HTML_STRIP -> new HtmlStripCharFilter();
            case MAPPING_SMART_QUOTES -> new SmartQuotesCharFilter();
            case NORMALIZE_DASHES -> new NormalizeDashesCharFilter();
        };
    }
}
