package org.example.analyzer.core.tokenfilter;

import org.example.analyzer.Token;
import java.text.Normalizer;
import java.util.List;

public class AsciiFoldTokenFilter implements TokenFilter {
    @Override
    public List<Token> apply(List<Token> tokens) {
        return tokens.stream()
                .map(t -> {
                    String norm = Normalizer.normalize(t.getTerm(), Normalizer.Form.NFD);
                    String ascii = norm.replaceAll("\\p{M}", "")
                            .replaceAll("[^\\p{ASCII}]", "");
                    return new Token(ascii);
                })
                .filter(t -> !t.getTerm().isEmpty())
                .toList();
    }
}
