package org.example.analyzer.core;

public class Stemmer {
    public String stem(String term) {
        String lower = term.toLowerCase();

        if (lower.endsWith("ing") && lower.length() > 4) {
            String base = lower.substring(0, lower.length() - 3);
            if (base.length() >= 2 &&
                    base.charAt(base.length() - 1) == base.charAt(base.length() - 2)) {
                base = base.substring(0, base.length() - 1);
            }
            return base;
        }
        if (lower.endsWith("ed") && lower.length() > 3) return lower.substring(0, lower.length() - 2);
        if (lower.endsWith("es") && lower.length() > 3) return lower.substring(0, lower.length() - 2);

        if (lower.endsWith("s") && lower.length() > 2 && !lower.endsWith("'s")) {
            return lower.substring(0, lower.length() - 1);
        }

        if (lower.endsWith("ly") && lower.length() > 3) return lower.substring(0, lower.length() - 2);

        return lower;
    }
}
