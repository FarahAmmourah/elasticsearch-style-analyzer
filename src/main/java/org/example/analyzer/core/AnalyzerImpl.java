package org.example.analyzer.core;

import org.example.analyzer.*;
import org.example.analyzer.enums.*;

import java.util.*;

public class AnalyzerImpl implements Analyzer {
    private final List<CharFilterType> charFilters;
    private final TokenizerType tokenizerType;
    private final List<TokenFilterType> tokenFilters;

    private final CharFilterProcessor charFilterProcessor = new CharFilterProcessor();
    private final TokenizerProcessor tokenizerProcessor = new TokenizerProcessor();
    private final TokenFilterProcessor tokenFilterProcessor = new TokenFilterProcessor();

    public AnalyzerImpl(List<CharFilterType> charFilters,
                        TokenizerType tokenizerType,
                        List<TokenFilterType> tokenFilters) {
        this.charFilters = charFilters;
        this.tokenizerType = tokenizerType;
        this.tokenFilters = tokenFilters;
    }
    @Override
    public List<Token> analyze(String text) {
        if (text == null || text.isEmpty()) {
            return new ArrayList<>();
        }

        for (CharFilterType cf : charFilters) {
            text = charFilterProcessor.applyCharFilter(cf, text);
           // System.out.println("DEBUG CharFilter [" + cf + "]: " + text);
        }

        List<Token> tokens = tokenizerProcessor.applyTokenizer(tokenizerType, text);
      //  System.out.println("DEBUG After Tokenizer: " + tokens);

        for (TokenFilterType tf : tokenFilters) {
            tokens = tokenFilterProcessor.applyTokenFilter(tf, tokens);
           // System.out.println("DEBUG After TokenFilter [" + tf + "]: " + tokens);
        }

        return tokens;
    }

}
