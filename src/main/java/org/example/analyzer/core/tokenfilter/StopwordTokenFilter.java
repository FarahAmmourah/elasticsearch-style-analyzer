package org.example.analyzer.core.tokenfilter;

import org.example.analyzer.Token;
import org.example.analyzer.StopWords;
import java.util.List;

public class StopwordTokenFilter implements TokenFilter {
    @Override
    public List<Token> apply(List<Token> tokens) {
        return tokens.stream()
                .filter(t -> !StopWords.ENGLISH.contains(t.getTerm().toLowerCase()))
                .toList();
    }
}
