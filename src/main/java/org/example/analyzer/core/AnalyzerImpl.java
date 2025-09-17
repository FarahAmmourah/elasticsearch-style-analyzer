package org.example.analyzer.core;

import org.example.analyzer.*;
import org.example.analyzer.core.charfilter.CharFilter;
import org.example.analyzer.core.tokenizer.Tokenizer;
import org.example.analyzer.core.tokenfilter.TokenFilter;

import java.util.List;

public class AnalyzerImpl implements Analyzer {
    private final List<CharFilter> charFilters;
    private final Tokenizer tokenizer;
    private final List<TokenFilter> tokenFilters;

    public AnalyzerImpl(List<CharFilter> charFilters,
                        Tokenizer tokenizer,
                        List<TokenFilter> tokenFilters) {
        this.charFilters = charFilters;
        this.tokenizer = tokenizer;
        this.tokenFilters = tokenFilters;
    }

    @Override
    public List<Token> analyze(String text) {
        if (text == null || text.isEmpty()) return List.of();

        for (CharFilter cf : charFilters) {
            text = cf.apply(text);
        }

        List<Token> tokens = tokenizer.tokenize(text);

        for (TokenFilter tf : tokenFilters) {
            tokens = tf.apply(tokens);
        }

        return tokens;
    }
}
