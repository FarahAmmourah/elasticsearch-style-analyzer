package org.example.analyzer.index;

import org.example.analyzer.Analyzer;
import org.example.analyzer.Token;

import java.util.*;
import java.util.stream.Collectors;

public class InvertedIndexCollection {
    private final Analyzer analyzer;
    private final Map<String, Set<Posting>> index = new HashMap<>();
    private final Map<String, String> documents = new HashMap<>();

    public InvertedIndexCollection(Analyzer analyzer) {
        this.analyzer = analyzer;
    }

    public void addDocument(String docId, String text) {
        if (docId == null || docId.isEmpty() || text == null || text.isEmpty()) {
            return;
        }

        documents.put(docId, text);

        analyzer.analyze(text).forEach(token ->
                index.computeIfAbsent(token.getTerm(), k -> new HashSet<>())
                        .add(new Posting(docId))
        );
    }

    public List<SearchResult> search(String query) {
        if (query == null || query.isEmpty()) {
            return List.of();
        }

        long time = IndexUtils.measureTime(() -> {});

        Set<String> uniqueQueryTokens = analyzer.analyze(query).stream()
                .map(Token::getTerm)
                .collect(Collectors.toSet());

        Map<String, Long> scores = uniqueQueryTokens.stream()
                .flatMap(term -> index.getOrDefault(term, Set.of()).stream())
                .map(Posting::getDocId)
                .collect(Collectors.groupingBy(docId -> docId, Collectors.counting()));

        List<SearchResult> results = scores.entrySet().stream()
                .map(e -> new SearchResult(e.getKey(), e.getValue().intValue()))
                .sorted()
                .collect(Collectors.toList());

        System.out.println("Search took " + time + " ms");
        return results;
    }
}
