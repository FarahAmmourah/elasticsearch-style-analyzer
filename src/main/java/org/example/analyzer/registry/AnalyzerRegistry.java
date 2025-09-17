package org.example.analyzer.registry;

import org.example.analyzer.*;
import org.example.analyzer.builder.*;
import org.example.analyzer.enums.*;

//import java.util.HashMap;
import java.util.Map;

public class AnalyzerRegistry {
    private static final Map<String, Analyzer> registry = Map.of(
            "standard", AnalyzerBuilder.create()
                    .addCharFilter(CharFilterType.HTML_STRIP)
                    .tokenizer(TokenizerType.STANDARD)
                    .addTokenFilter(TokenFilterType.LOWERCASE)
                    .addTokenFilter(TokenFilterType.ASCII_FOLD)
                    .build(),

            "english", AnalyzerBuilder.create()
                    .addCharFilter(CharFilterType.HTML_STRIP)
                    .addCharFilter(CharFilterType.MAPPING_SMART_QUOTES)
                    .tokenizer(TokenizerType.STANDARD)
                    .addTokenFilter(TokenFilterType.LOWERCASE)
                    .addTokenFilter(TokenFilterType.ASCII_FOLD)
                    .addTokenFilter(TokenFilterType.STOP_EN)
                    .addTokenFilter(TokenFilterType.PORTER_LITE)
                    .build()
    );


    public static void register(String name, Analyzer analyzer) {
        registry.put(name, analyzer);
    }

    public static Analyzer get(String name) {
        return registry.get(name);
    }
}
