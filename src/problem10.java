import java.util.*;

class Video {
    String id;
    String data;

    public Video(String id, String data) {
        this.id = id;
        this.data = data;
    }
}

class LRUCache<K,V> extends LinkedHashMap<K,V> {

    private int capacity;

    public LRUCache(int capacity) {
        super(capacity,0.75f,true); // access-order
        this.capacity = capacity;
    }

    protected boolean removeEldestEntry(Map.Entry<K,V> eldest) {
        return size() > capacity;
    }
}

class Problem10 {

    // L1 cache (RAM)
    private LRUCache<String, Video> L1 = new LRUCache<>(10000);

    // L2 cache (SSD simulation)
    private LRUCache<String, Video> L2 = new LRUCache<>(100000);

    // L3 database
    private Map<String, Video> L3 = new HashMap<>();

    // statistics
    private int L1hits=0;
    private int L2hits=0;
    private int L3hits=0;


    // add video to database
    public void addVideo(Video v){
        L3.put(v.id,v);
    }


    // get video
    public Video getVideo(String id){

        // L1 check
        if(L1.containsKey(id)){
            L1hits++;
            System.out.println("L1 Cache HIT");
            return L1.get(id);
        }

        System.out.println("L1 Cache MISS");

        // L2 check
        if(L2.containsKey(id)){
            L2hits++;
            System.out.println("L2 Cache HIT → Promoted to L1");

            Video v = L2.get(id);
            L1.put(id,v);

            return v;
        }

        System.out.println("L2 Cache MISS");

        // L3 database
        if(L3.containsKey(id)){
            L3hits++;

            System.out.println("L3 Database HIT → Added to L2");

            Video v = L3.get(id);
            L2.put(id,v);

            return v;
        }

        System.out.println("Video not found");
        return null;
    }


    // statistics
    public void getStatistics(){

        int total = L1hits+L2hits+L3hits;

        System.out.println("\nCache Statistics:");

        if(total==0){
            System.out.println("No requests yet");
            return;
        }

        System.out.println("L1 Hit Rate: "+(L1hits*100.0/total)+"%");
        System.out.println("L2 Hit Rate: "+(L2hits*100.0/total)+"%");
        System.out.println("L3 Hit Rate: "+(L3hits*100.0/total)+"%");
    }


    public static void main(String[] args){

        Problem10 cache = new Problem10();

        cache.addVideo(new Video("video_123","Movie Data A"));
        cache.addVideo(new Video("video_999","Movie Data B"));

        cache.getVideo("video_123");
        cache.getVideo("video_123");

        cache.getVideo("video_999");

        cache.getStatistics();
    }
}