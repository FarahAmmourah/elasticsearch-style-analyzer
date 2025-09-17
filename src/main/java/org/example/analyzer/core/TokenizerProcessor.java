package org.example.analyzer.core;

import org.example.analyzer.Token;
import org.example.analyzer.enums.TokenizerType;

import java.util.*;
import java.util.regex.*;

public class TokenizerProcessor {
    public List<Token> applyTokenizer(TokenizerType type, String input) {
        List<Token> result = new ArrayList<>();
        switch (type) {
            case WHITESPACE:
                for (String s : input.split("\\s+")) {
                    if (!s.isEmpty() && !s.equalsIgnoreCase("h")) {
                        result.add(new Token(s));
                    }
                }
                break;

            case STANDARD:
                Matcher m = Pattern.compile("\\p{L}+(?:['’]\\p{L}+)*")
                        .matcher(input);
                while (m.find()) {
                    String token = m.group();
                    if (!token.equalsIgnoreCase("h")) {
                        result.add(new Token(token));
                    }
                }
                break;
        }
        return result;
    }
}
