/**
 * Part8 Thread‑safe shared park‑wide visitor counter
 * synchronized to prevent race‑condition under multi‑thread access
 */
public class ParkCounter {
    private int totalServedVisitors;

    public ParkCounter() {
        totalServedVisitors = 0;
    }

    public synchronized void addVisitors(int number) {
        totalServedVisitors += number;
    }

    public synchronized int getTotal() {
        return totalServedVisitors;
    }
}
