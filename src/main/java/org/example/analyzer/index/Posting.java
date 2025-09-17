package org.example.analyzer.index;

public class Posting {
    private final String docId;

    public Posting(String docId) {
        this.docId = docId;
    }

    public String getDocId() {
        return docId;
    }

    @Override
    public String toString() {
        return docId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Posting)) return false;
        Posting posting = (Posting) o;
        return docId.equals(posting.docId);
    }

    @Override
    public int hashCode() {
        return docId.hashCode();
    }
}
