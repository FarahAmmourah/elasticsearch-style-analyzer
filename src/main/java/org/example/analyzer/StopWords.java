package org.example.analyzer;

import java.util.Set;


public final class StopWords {

    private StopWords() {}
    public static final Set<String> ENGLISH = Set.of(
            "the", "and", "of", "to", "in",
            "a", "an", "is", "it", "for", "on"

    );

}