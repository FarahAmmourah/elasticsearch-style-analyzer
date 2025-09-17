package org.example.analyzer.core.tokenfilter;

import org.example.analyzer.enums.TokenFilterType;

public class TokenFilterFactory {
    public static TokenFilter getFilter(TokenFilterType type) {
        return switch (type) {
            case LOWERCASE -> new LowercaseTokenFilter();
            case STOP_EN -> new StopwordTokenFilter();
            case ASCII_FOLD -> new AsciiFoldTokenFilter();
            case PORTER_LITE -> new PorterLiteTokenFilter();
            case EDGE_NGRAM_1_3 -> new EdgeNGramTokenFilter();
        };
    }
}
