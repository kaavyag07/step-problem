import java.util.*;

class Transaction {
    int id;
    int amount;
    String merchant;
    String account;
    int time; // minutes since start of day

    public Transaction(int id, int amount, String merchant, String account, int time) {
        this.id = id;
        this.amount = amount;
        this.merchant = merchant;
        this.account = account;
        this.time = time;
    }
}

class Problem9 {

    List<Transaction> transactions = new ArrayList<>();


    // add transaction
    public void addTransaction(Transaction t) {
        transactions.add(t);
    }


    // Classic Two-Sum
    public void findTwoSum(int target) {

        Map<Integer, Transaction> map = new HashMap<>();

        for (Transaction t : transactions) {

            int complement = target - t.amount;

            if (map.containsKey(complement)) {

                Transaction other = map.get(complement);

                System.out.println("TwoSum Match → (" +
                        other.id + ", " + t.id + ")");
            }

            map.put(t.amount, t);
        }
    }


    // Two-Sum within 1 hour window
    public void findTwoSumTimeWindow(int target) {

        Map<Integer, Transaction> map = new HashMap<>();

        for (Transaction t : transactions) {

            int complement = target - t.amount;

            if (map.containsKey(complement)) {

                Transaction other = map.get(complement);

                if (Math.abs(t.time - other.time) <= 60) {

                    System.out.println("TimeWindow Match → (" +
                            other.id + ", " + t.id + ")");
                }
            }

            map.put(t.amount, t);
        }
    }


    // Duplicate detection
    public void detectDuplicates() {

        Map<String, List<Transaction>> map = new HashMap<>();

        for (Transaction t : transactions) {

            String key = t.amount + "_" + t.merchant;

            map.putIfAbsent(key, new ArrayList<>());
            map.get(key).add(t);
        }

        for (String key : map.keySet()) {

            List<Transaction> list = map.get(key);

            if (list.size() > 1) {

                System.out.println("Duplicate Transaction →");

                for (Transaction t : list) {
                    System.out.println("ID: " + t.id +
                            " Account: " + t.account);
                }
            }
        }
    }


    // K-Sum (simple recursive)
    public void findKSum(int k, int target) {

        backtrack(new ArrayList<>(), 0, k, target);
    }

    private void backtrack(List<Transaction> current,
                           int index,
                           int k,
                           int remaining) {

        if (current.size() == k && remaining == 0) {

            System.out.print("KSum Match → ");

            for (Transaction t : current)
                System.out.print(t.id + " ");

            System.out.println();
            return;
        }

        if (current.size() >= k || index >= transactions.size())
            return;

        Transaction t = transactions.get(index);

        current.add(t);
        backtrack(current, index + 1, k, remaining - t.amount);

        current.remove(current.size() - 1);
        backtrack(current, index + 1, k, remaining);
    }


    public static void main(String[] args) {

        Problem9 system = new Problem9();

        system.addTransaction(new Transaction(1, 500, "StoreA", "acc1", 600));
        system.addTransaction(new Transaction(2, 300, "StoreB", "acc2", 615));
        system.addTransaction(new Transaction(3, 200, "StoreC", "acc3", 630));
        system.addTransaction(new Transaction(4, 500, "StoreA", "acc4", 640));

        system.findTwoSum(500);

        system.findTwoSumTimeWindow(500);

        system.detectDuplicates();

        system.findKSum(3, 1000);
    }
}