package org.example.analyzer.core.tokenizer;

import org.example.analyzer.Token;
import java.util.Arrays;
import java.util.List;

public class WhitespaceTokenizer implements Tokenizer {
    @Override
    public List<Token> tokenize(String input) {
        return Arrays.stream(input.split("\\s+"))
                .filter(s -> !s.isEmpty())
                .map(Token::new)
                .toList();
    }
}
