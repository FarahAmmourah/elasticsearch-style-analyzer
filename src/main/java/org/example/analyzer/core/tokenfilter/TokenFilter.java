package org.example.analyzer.core.tokenfilter;

import org.example.analyzer.Token;
import java.util.List;

public interface TokenFilter {
    List<Token> apply(List<Token> tokens);
}
