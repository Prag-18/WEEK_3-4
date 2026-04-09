import java.util.*;

class Client {
    String id;
    int riskScore;
    double accountBalance;

    Client(String id, int riskScore, double accountBalance) {
        this.id = id;
        this.riskScore = riskScore;
        this.accountBalance = accountBalance;
    }

    @Override
    public String toString() {
        return id + "(" + riskScore + ", $" + accountBalance + ")";
    }
}

public class ClientRiskSorter {

    // Bubble Sort (ascending riskScore)
    public static void bubbleSort(Client[] clients) {
        int n = clients.length;
        int swapCount = 0;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (clients[j].riskScore > clients[j+1].riskScore) {
                    Client temp = clients[j];
                    clients[j] = clients[j+1];
                    clients[j+1] = temp;
                    swapCount++;
                    System.out.println("Swap: " + clients[j] + " <-> " + clients[j+1]);
                }
            }
        }
        System.out.println("Total swaps: " + swapCount);
    }

    // Insertion Sort (descending riskScore, then accountBalance)
    public static void insertionSort(Client[] clients) {
        for (int i = 1; i < clients.length; i++) {
            Client key = clients[i];
            int j = i - 1;
            while (j >= 0 && 
                  (clients[j].riskScore < key.riskScore || 
                  (clients[j].riskScore == key.riskScore && clients[j].accountBalance < key.accountBalance))) {
                clients[j+1] = clients[j];
                j--;
            }
            clients[j+1] = key;
        }
    }

    // Get top N risk clients
    public static List<Client> topRisks(Client[] clients, int n) {
        List<Client> top = new ArrayList<>();
        for (int i = 0; i < Math.min(n, clients.length); i++) {
            top.add(clients[i]);
        }
        return top;
    }

    public static void main(String[] args) {
        Client[] clients = {
            new Client("clientC", 80, 1000),
            new Client("clientA", 20, 500),
            new Client("clientB", 50, 750)
        };

        // Bubble Sort demo
        bubbleSort(clients);
        System.out.println("Bubble (asc): " + Arrays.toString(clients));

        // Insertion Sort demo
        insertionSort(clients);
        System.out.println("Insertion (desc): " + Arrays.toString(clients));

        // Top risks
        List<Client> top3 = topRisks(clients, 3);
        System.out.println("Top 3 risks: " + top3);
    }
}