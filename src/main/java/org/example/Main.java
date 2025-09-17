package org.example;

import org.example.analyzer.builder.AnalyzerBuilder;
import org.example.analyzer.enums.TokenizerType;
import org.example.analyzer.enums.TokenFilterType;
import org.example.analyzer.index.InvertedIndexCollection;

public class Main {
    public static void main(String[] args) {
        var analyzer = AnalyzerBuilder.create()
                .tokenizer(TokenizerType.STANDARD)
                .addTokenFilter(TokenFilterType.LOWERCASE)
                .build();

        InvertedIndexCollection idx = new InvertedIndexCollection(analyzer);

        idx.addDocument("doc1", "Hello world");
        idx.addDocument("doc2", "Hello there");

        System.out.println(idx.search("hello world"));

    }
}
