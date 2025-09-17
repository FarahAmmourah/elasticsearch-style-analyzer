package org.example.analyzer.core.tokenizer;

import org.example.analyzer.enums.TokenizerType;

public class TokenizerFactory {
    public static Tokenizer getTokenizer(TokenizerType type) {
        return switch (type) {
            case WHITESPACE -> new WhitespaceTokenizer();
            case STANDARD -> new StandardTokenizer();
        };
    }
}
