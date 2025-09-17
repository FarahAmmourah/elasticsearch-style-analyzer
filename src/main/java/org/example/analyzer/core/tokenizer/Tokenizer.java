package org.example.analyzer.core.tokenizer;

import org.example.analyzer.Token;
import java.util.List;

public interface Tokenizer {
    List<Token> tokenize(String input);
}
