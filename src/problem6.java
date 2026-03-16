import java.util.HashMap;
import java.util.Map;

class TokenBucket {

    int tokens;
    int maxTokens;
    long lastRefillTime;
    int refillRate; // tokens per second

    public TokenBucket(int maxTokens, int refillRate) {
        this.tokens = maxTokens;
        this.maxTokens = maxTokens;
        this.refillRate = refillRate;
        this.lastRefillTime = System.currentTimeMillis();
    }

    // refill tokens based on time passed
    private void refill() {

        long now = System.currentTimeMillis();
        long seconds = (now - lastRefillTime) / 1000;

        if (seconds > 0) {

            int tokensToAdd = (int) (seconds * refillRate);

            tokens = Math.min(maxTokens, tokens + tokensToAdd);
            lastRefillTime = now;
        }
    }

    // check if request allowed
    public synchronized boolean allowRequest() {

        refill();

        if (tokens > 0) {
            tokens--;
            return true;
        }

        return false;
    }

    public int getRemainingTokens() {
        refill();
        return tokens;
    }
}

class Problem6 {

    // clientId → token bucket
    private Map<String, TokenBucket> clients = new HashMap<>();

    private final int MAX_REQUESTS = 1000;
    private final int REFILL_RATE = 1000 / 3600; // tokens per second


    public boolean checkRateLimit(String clientId) {

        clients.putIfAbsent(clientId,
                new TokenBucket(MAX_REQUESTS, REFILL_RATE));

        TokenBucket bucket = clients.get(clientId);

        boolean allowed = bucket.allowRequest();

        if (allowed) {

            System.out.println("Allowed (" +
                    bucket.getRemainingTokens() + " requests remaining)");

        } else {

            System.out.println("Denied (Rate limit exceeded)");
        }

        return allowed;
    }


    public void getRateLimitStatus(String clientId) {

        if (!clients.containsKey(clientId)) {
            System.out.println("No requests made yet");
            return;
        }

        TokenBucket bucket = clients.get(clientId);

        int remaining = bucket.getRemainingTokens();
        int used = MAX_REQUESTS - remaining;

        System.out.println("{used: " + used +
                ", limit: " + MAX_REQUESTS +
                ", remaining: " + remaining + "}");
    }


    public static void main(String[] args) {

        Problem6 limiter = new Problem6();

        String client = "abc123";

        for (int i = 0; i < 5; i++) {
            limiter.checkRateLimit(client);
        }

        limiter.getRateLimitStatus(client);
    }
}