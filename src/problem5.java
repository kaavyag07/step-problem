import java.util.*;

class PageEvent {
    String url;
    String userId;
    String source;

    PageEvent(String url, String userId, String source) {
        this.url = url;
        this.userId = userId;
        this.source = source;
    }
}

class Problem5 {

    // page → visit count
    private Map<String, Integer> pageViews = new HashMap<>();

    // page → unique visitors
    private Map<String, Set<String>> uniqueVisitors = new HashMap<>();

    // traffic source → count
    private Map<String, Integer> trafficSources = new HashMap<>();


    // Process incoming event
    public void processEvent(PageEvent event) {

        // count page views
        pageViews.put(event.url,
                pageViews.getOrDefault(event.url, 0) + 1);

        // track unique visitors
        uniqueVisitors.putIfAbsent(event.url, new HashSet<>());
        uniqueVisitors.get(event.url).add(event.userId);

        // track traffic sources
        trafficSources.put(event.source,
                trafficSources.getOrDefault(event.source, 0) + 1);
    }


    // Get top 10 pages
    public List<Map.Entry<String, Integer>> getTopPages() {

        List<Map.Entry<String, Integer>> pages =
                new ArrayList<>(pageViews.entrySet());

        pages.sort((a, b) -> b.getValue() - a.getValue());

        return pages.subList(0, Math.min(10, pages.size()));
    }


    // Dashboard output
    public void getDashboard() {

        System.out.println("Top Pages:");

        for (Map.Entry<String, Integer> entry : getTopPages()) {

            String page = entry.getKey();
            int views = entry.getValue();
            int unique = uniqueVisitors.get(page).size();

            System.out.println(page + " - " + views +
                    " views (" + unique + " unique)");
        }

        System.out.println("\nTraffic Sources:");

        for (String source : trafficSources.keySet()) {

            System.out.println(source + " → " +
                    trafficSources.get(source));
        }
    }


    public static void main(String[] args) throws InterruptedException {

        Problem5 analytics = new Problem5();

        analytics.processEvent(
                new PageEvent("/article/breaking-news", "user_123", "google"));

        analytics.processEvent(
                new PageEvent("/article/breaking-news", "user_456", "facebook"));

        analytics.processEvent(
                new PageEvent("/sports/championship", "user_789", "google"));

        analytics.processEvent(
                new PageEvent("/article/breaking-news", "user_123", "direct"));

        analytics.getDashboard();
    }
}