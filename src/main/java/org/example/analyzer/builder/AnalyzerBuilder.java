package org.example.analyzer.builder;

import org.example.analyzer.*;
import org.example.analyzer.core.AnalyzerImpl;
import org.example.analyzer.core.charfilter.CharFilter;
import org.example.analyzer.core.charfilter.CharFilterFactory;
import org.example.analyzer.core.tokenizer.Tokenizer;
import org.example.analyzer.core.tokenizer.TokenizerFactory;
import org.example.analyzer.core.tokenfilter.TokenFilter;
import org.example.analyzer.core.tokenfilter.TokenFilterFactory;
import org.example.analyzer.enums.CharFilterType;
import org.example.analyzer.enums.TokenizerType;
import org.example.analyzer.enums.TokenFilterType;

import java.util.ArrayList;
import java.util.List;

public class AnalyzerBuilder {
    private final List<CharFilter> charFilters = new ArrayList<>();
    private Tokenizer tokenizer;
    private final List<TokenFilter> tokenFilters = new ArrayList<>();

    public static AnalyzerBuilder create() {
        return new AnalyzerBuilder();
    }

    public AnalyzerBuilder addCharFilter(CharFilter filter) {
        this.charFilters.add(filter);
        return this;
    }

    public AnalyzerBuilder tokenizer(Tokenizer tokenizer) {
        this.tokenizer = tokenizer;
        return this;
    }

    public AnalyzerBuilder addTokenFilter(TokenFilter filter) {
        this.tokenFilters.add(filter);
        return this;
    }

    public AnalyzerBuilder addCharFilter(CharFilterType type) {
        this.charFilters.add(CharFilterFactory.getFilter(type));
        return this;
    }

    public AnalyzerBuilder tokenizer(TokenizerType type) {
        this.tokenizer = TokenizerFactory.getTokenizer(type);
        return this;
    }

    public AnalyzerBuilder addTokenFilter(TokenFilterType type) {
        this.tokenFilters.add(TokenFilterFactory.getFilter(type));
        return this;
    }

    public Analyzer build() {
        return new AnalyzerImpl(charFilters, tokenizer, tokenFilters);
    }
}
