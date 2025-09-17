package org.example.analyzer.index;

public class SearchResult implements Comparable<SearchResult> {
    private final String docId;
    private final int score;

    public SearchResult(String docId, int score) {
        this.docId = docId;
        this.score = score;
    }

    public String getDocId() {
        return docId;
    }

    public int getScore() {
        return score;
    }

    @Override
    public int compareTo(SearchResult other) {
        int cmp = Integer.compare(other.score, this.score); // score desc
        if (cmp == 0) {
            return this.docId.compareTo(other.docId); // docId asc
        }
        return cmp;
    }

    @Override
    public String toString() {
        return docId + " (score=" + score + ")";
    }
}
