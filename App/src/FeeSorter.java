import java.util.*;

class Transaction {
    String id;
    double fee;
    String timestamp; // e.g., "HH:mm"

    Transaction(String id, double fee, String timestamp) {
        this.id = id;
        this.fee = fee;
        this.timestamp = timestamp;
    }

    @Override
    public String toString() {
        return id + ": " + fee + "@" + timestamp;
    }
}

public class FeeSorter {

    // Bubble Sort
    public static void bubbleSort(List<Transaction> txns) {
        int n = txns.size();
        boolean swapped;
        for (int i = 0; i < n - 1; i++) {
            swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (txns.get(j).fee > txns.get(j+1).fee) {
                    Collections.swap(txns, j, j+1); // requires java.util.Collections
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }

    // Insertion Sort
    public static void insertionSort(List<Transaction> txns) {
        for (int i = 1; i < txns.size(); i++) {
            Transaction key = txns.get(i);
            int j = i - 1;
            while (j >= 0 &&
                    (txns.get(j).fee > key.fee ||
                            (txns.get(j).fee == key.fee && txns.get(j).timestamp.compareTo(key.timestamp) > 0))) {
                txns.set(j+1, txns.get(j));
                j--;
            }
            txns.set(j+1, key);
        }
    }

    // Outlier detection
    public static List<Transaction> detectOutliers(List<Transaction> txns) {
        List<Transaction> outliers = new ArrayList<>();
        for (Transaction t : txns) {
            if (t.fee > 50.0) {
                outliers.add(t);
            }
        }
        return outliers;
    }

    public static void main(String[] args) {
        List<Transaction> transactions = new ArrayList<>();
        transactions.add(new Transaction("id1", 10.5, "10:00"));
        transactions.add(new Transaction("id2", 25.0, "09:30"));
        transactions.add(new Transaction("id3", 5.0, "10:15"));

        bubbleSort(transactions);
        System.out.println("BubbleSort (fees): " + transactions);

        insertionSort(transactions);
        System.out.println("InsertionSort (fee+ts): " + transactions);

        List<Transaction> outliers = detectOutliers(transactions);
        System.out.println("High-fee outliers: " + outliers);
    }
}