package org.example.analyzer.core;

import org.example.analyzer.*;
import org.example.analyzer.enums.TokenFilterType;

import java.text.Normalizer;
import java.util.*;
import java.util.stream.Collectors;

public class TokenFilterProcessor {
    private final Stemmer stemmer = new Stemmer();

    public List<Token> applyTokenFilter(TokenFilterType type, List<Token> tokens) {
        switch (type) {
            case LOWERCASE:
                return tokens.stream()
                        .map(t -> new Token(t.getTerm().toLowerCase()))
                        .collect(Collectors.toList());

            case STOP_EN:
                return tokens.stream()
                        .filter(t -> !StopWords.ENGLISH.contains(t.getTerm().toLowerCase()))
                        .collect(Collectors.toList());

            case ASCII_FOLD:
                return tokens.stream()
                        .map(t -> {
                            String norm = Normalizer.normalize(t.getTerm(), Normalizer.Form.NFD);
                            String ascii = norm.replaceAll("\\p{M}", "");
                            ascii = ascii.replaceAll("[^\\p{ASCII}]", "");

                            return new Token(ascii);
                        })
                        .filter(t -> !t.getTerm().isEmpty())
                        .collect(Collectors.toList());


            case PORTER_LITE:
                return tokens.stream()
                        .map(t -> new Token(stemmer.stem(t.getTerm())))
                        .collect(Collectors.toList());

            case EDGE_NGRAM_1_3:
                List<Token> out = new ArrayList<>();
                for (Token t : tokens) {
                    String term = t.getTerm();
                    int max = Math.min(3, term.length());
                    for (int i = 1; i <= max; i++) {
                        out.add(new Token(term.substring(0, i)));
                    }
                }
                return out;

            default:
                return tokens;
        }
    }
}
