package org.example.analyzer.builder;

import org.example.analyzer.*;
import org.example.analyzer.core.AnalyzerImpl;
import org.example.analyzer.enums.*;

import java.util.ArrayList;
import java.util.List;

public class AnalyzerBuilder {
    private final List<CharFilterType> charFilters = new ArrayList<>();
    private TokenizerType tokenizerType;
    private final List<TokenFilterType> tokenFilters = new ArrayList<>();

    public static AnalyzerBuilder create() {
        return new AnalyzerBuilder();
    }

    public AnalyzerBuilder addCharFilter(CharFilterType type) {
        this.charFilters.add(type);
        return this;
    }

    public AnalyzerBuilder tokenizer(TokenizerType type) {
        this.tokenizerType = type;
        return this;
    }

    public AnalyzerBuilder addTokenFilter(TokenFilterType type) {
        this.tokenFilters.add(type);
        return this;
    }

    public Analyzer build() {
        return new AnalyzerImpl(charFilters, tokenizerType, tokenFilters);
    }
}
