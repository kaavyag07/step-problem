import java.util.*;

class TrieNode {
    Map<Character, TrieNode> children = new HashMap<>();
    List<String> queries = new ArrayList<>();
}

class Problem7 {

    private TrieNode root = new TrieNode();

    // query → frequency
    private Map<String, Integer> frequencyMap = new HashMap<>();


    // insert query into trie
    public void addQuery(String query) {

        frequencyMap.put(query,
                frequencyMap.getOrDefault(query, 0) + 1);

        TrieNode node = root;

        for (char c : query.toCharArray()) {

            node.children.putIfAbsent(c, new TrieNode());
            node = node.children.get(c);

            node.queries.add(query);
        }
    }


    // search suggestions
    public List<String> search(String prefix) {

        TrieNode node = root;

        for (char c : prefix.toCharArray()) {

            if (!node.children.containsKey(c))
                return new ArrayList<>();

            node = node.children.get(c);
        }

        List<String> candidates = node.queries;

        // top 10 suggestions
        PriorityQueue<String> pq =
                new PriorityQueue<>((a, b) ->
                        frequencyMap.get(a) - frequencyMap.get(b));

        for (String q : candidates) {

            pq.offer(q);

            if (pq.size() > 10)
                pq.poll();
        }

        List<String> result = new ArrayList<>();

        while (!pq.isEmpty())
            result.add(pq.poll());

        Collections.reverse(result);

        return result;
    }


    // update frequency after search
    public void updateFrequency(String query) {

        frequencyMap.put(query,
                frequencyMap.getOrDefault(query, 0) + 1);
    }


    public static void main(String[] args) {

        Problem7 auto = new Problem7();

        auto.addQuery("java tutorial");
        auto.addQuery("javascript");
        auto.addQuery("java download");
        auto.addQuery("java 21 features");
        auto.addQuery("java stream api");

        auto.updateFrequency("java tutorial");
        auto.updateFrequency("java tutorial");

        List<String> suggestions = auto.search("jav");

        System.out.println("Suggestions:");

        for (String s : suggestions) {

            System.out.println(s + " (" +
                    auto.frequencyMap.get(s) + " searches)");
        }
    }
}