package org.example.analyzer.registry;

import org.example.analyzer.*;
import org.example.analyzer.builder.AnalyzerBuilder;
import org.example.analyzer.core.charfilter.*;
import org.example.analyzer.core.tokenizer.*;
import org.example.analyzer.core.tokenfilter.*;

import java.util.HashMap;
import java.util.Map;

public class AnalyzerRegistry {
    private static final Map<String, Analyzer> registry = new HashMap<>();

    static {
        registry.put("standard",
                AnalyzerBuilder.create()
                        .addCharFilter(new HtmlStripCharFilter())
                        .tokenizer(new StandardTokenizer())
                        .addTokenFilter(new LowercaseTokenFilter())
                        .addTokenFilter(new AsciiFoldTokenFilter())
                        .build()
        );

        registry.put("english",
                AnalyzerBuilder.create()
                        .addCharFilter(new HtmlStripCharFilter())
                        .addCharFilter(new SmartQuotesCharFilter())
                        .tokenizer(new StandardTokenizer())
                        .addTokenFilter(new LowercaseTokenFilter())
                        .addTokenFilter(new AsciiFoldTokenFilter())
                        .addTokenFilter(new StopwordTokenFilter())
                        .addTokenFilter(new PorterLiteTokenFilter())
                        .build()
        );
    }

    public static void register(String name, Analyzer analyzer) {
        registry.put(name, analyzer);}

    public static Analyzer get(String name) {
        return registry.get(name);}
}
