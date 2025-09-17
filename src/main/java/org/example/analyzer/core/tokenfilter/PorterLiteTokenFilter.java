package org.example.analyzer.core.tokenfilter;

import org.example.analyzer.Token;
import org.example.analyzer.core.Stemmer;
import java.util.List;

public class PorterLiteTokenFilter implements TokenFilter {
    private final Stemmer stemmer = new Stemmer();

    @Override
    public List<Token> apply(List<Token> tokens) {
        return tokens.stream()
                .map(t -> new Token(stemmer.stem(t.getTerm())))
                .toList();
    }
}
