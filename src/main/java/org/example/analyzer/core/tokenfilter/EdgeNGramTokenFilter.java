package org.example.analyzer.core.tokenfilter;

import org.example.analyzer.Token;
import java.util.ArrayList;
import java.util.List;

public class EdgeNGramTokenFilter implements TokenFilter {
    @Override
    public List<Token> apply(List<Token> tokens) {
        List<Token> out = new ArrayList<>();
        for (Token t : tokens) {
            String term = t.getTerm();
            int max = Math.min(3, term.length());
            for (int i = 1; i <= max; i++) {
                out.add(new Token(term.substring(0, i)));
            }
        }
        return out;
    }
}
