package org.example.analyzer.core.tokenizer;

import org.example.analyzer.Token;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StandardTokenizer implements Tokenizer {
    @Override
    public List<Token> tokenize(String input) {
        List<Token> result = new ArrayList<>();
        Matcher m = Pattern.compile("\\p{L}+(?:['’]\\p{L}+)*").matcher(input);
        while (m.find()) {
            result.add(new Token(m.group()));
        }
        return result;
    }
}
