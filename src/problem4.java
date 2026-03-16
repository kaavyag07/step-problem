import java.util.*;

class Problem4 {

    // n-gram -> set of document IDs
    private Map<String, Set<String>> ngramIndex = new HashMap<>();

    private int N = 5; // 5-grams

    // Store document in index
    public void addDocument(String docId, String text) {

        List<String> ngrams = extractNgrams(text);

        for (String gram : ngrams) {

            ngramIndex.putIfAbsent(gram, new HashSet<>());
            ngramIndex.get(gram).add(docId);
        }
    }

    // Analyze a new document
    public void analyzeDocument(String docId, String text) {

        List<String> ngrams = extractNgrams(text);

        Map<String, Integer> matchCounts = new HashMap<>();

        for (String gram : ngrams) {

            if (ngramIndex.containsKey(gram)) {

                for (String existingDoc : ngramIndex.get(gram)) {

                    matchCounts.put(existingDoc,
                            matchCounts.getOrDefault(existingDoc, 0) + 1);
                }
            }
        }

        System.out.println("Extracted " + ngrams.size() + " n-grams");

        for (String doc : matchCounts.keySet()) {

            int matches = matchCounts.get(doc);

            double similarity = (matches * 100.0) / ngrams.size();

            System.out.println("Found " + matches +
                    " matching n-grams with " + doc);

            System.out.println("Similarity: " +
                    String.format("%.2f", similarity) + "%");

            if (similarity > 60) {
                System.out.println("PLAGIARISM DETECTED");
            }
        }
    }

    // Extract n-grams
    private List<String> extractNgrams(String text) {

        List<String> grams = new ArrayList<>();

        String[] words = text.split("\\s+");

        for (int i = 0; i <= words.length - N; i++) {

            StringBuilder gram = new StringBuilder();

            for (int j = 0; j < N; j++) {
                gram.append(words[i + j]).append(" ");
            }

            grams.add(gram.toString().trim());
        }

        return grams;
    }

    public static void main(String[] args) {

        Problem4 detector = new Problem4();

        String essay1 = "data structures and algorithms are important in computer science";
        String essay2 = "algorithms and data structures are important in modern computing";
        String newEssay = "data structures and algorithms are important in computer science education";

        detector.addDocument("essay_089.txt", essay1);
        detector.addDocument("essay_092.txt", essay2);

        detector.analyzeDocument("essay_123.txt", newEssay);
    }
}