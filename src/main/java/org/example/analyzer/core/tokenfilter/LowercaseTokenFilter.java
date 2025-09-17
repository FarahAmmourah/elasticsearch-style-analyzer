package org.example.analyzer.core.tokenfilter;

import org.example.analyzer.Token;
import java.util.List;

public class LowercaseTokenFilter implements TokenFilter {
    @Override
    public List<Token> apply(List<Token> tokens) {
        return tokens.stream()
                .map(t -> new Token(t.getTerm().toLowerCase()))
                .toList();
    }
}
