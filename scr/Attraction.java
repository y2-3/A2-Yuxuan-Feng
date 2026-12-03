import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * Part2 Abstract superclass for Ride and Show
 * Shared state: id, name, operator, maxVisitorsPerCycle, cycleCount
 * Part3 waitingQueue Queue FIFO
 * Part4 servedVisitorHistory List allows duplicate visitors
 */
public abstract class Attraction {
    private final int attractionId;
    private final String attractionName;
    private Staff operator;
    private final int maxVisitorsPerCycle;
    private int totalCycleExecuted;

    protected Queue<Visitor> waitingQueue;
    protected List<Visitor> servedVisitorHistory;

    public Attraction(int attractionId, String attractionName, int maxVisitorsPerCycle) {
        this.attractionId = attractionId;
        this.attractionName = attractionName;
        this.maxVisitorsPerCycle = maxVisitorsPerCycle;
        this.totalCycleExecuted = 0;
        this.operator = null;
        waitingQueue = new LinkedList<>();
        servedVisitorHistory = new LinkedList<>();
    }

    public void assignOperator(Staff op) {
        this.operator = op;
        System.out.println("[Attraction " + attractionName + "] Assigned operator: " + op);
    }

    public void removeOperator() {
        System.out.println("[Attraction " + attractionName + "] Operator removed");
        this.operator = null;
    }

    public Staff getOperator() {
        return operator;
    }

    public int getAttractionId() {
        return attractionId;
    }

    public String getAttractionName() {
        return attractionName;
    }

    public int getMaxVisitorsPerCycle() {
        return maxVisitorsPerCycle;
    }

    public int getTotalCycleExecuted() {
        return totalCycleExecuted;
    }

    protected void increaseCycleCount() {
        totalCycleExecuted++;
    }

    // ========== PART3 Waiting queue FIFO ==========
    public void addVisitorToQueue(Visitor visitor) {
        waitingQueue.offer(visitor);
        System.out.println("[Queue‑ADD] Visitor added to queue: " + visitor);
    }

    public Visitor getNextWaitingVisitor() {
        Visitor next = waitingQueue.poll();
        if (next != null) {
            System.out.println("[Queue‑POLL] Fetch next visitor: " + next);
        } else {
            System.out.println("[Queue‑POLL] No visitors waiting");
        }
        return next;
    }

    public void printWaitingQueue() {
        System.out.println("--- Waiting Queue of " + attractionName + " ---");
        for (Visitor v : waitingQueue) {
            System.out.println(v);
        }
    }

    // ========== PART4 Visit History ==========
    public void addVisitorToHistory(Visitor visitor) {
        servedVisitorHistory.add(visitor);
        System.out.println("[History‑ADD] Record served visitor: " + visitor);
    }

    public boolean visitorExistsInHistory(Visitor visitor) {
        return servedVisitorHistory.contains(visitor);
    }

    public int getHistoryRecordSize() {
        return servedVisitorHistory.size();
    }

    public void printFullHistory() {
        System.out.println("--- Visit History of " + attractionName + " ---");
        for (Visitor v : servedVisitorHistory) {
            System.out.println(v);
        }
    }

    /** Part4: print history sorted by visitor age */
    public void printHistoryOrderedByAge() {
        System.out.println("\n==== History sorted by age ====");
        List<Visitor> copy = new LinkedList<>(servedVisitorHistory);
        copy.sort(Visitor::compareTo);
        for (Visitor v : copy) {
            System.out.println(v);
        }
    }

    /** Part4: sort by name, then homeCity (two‑field comparator) */
    public void printHistoryOrderedByNameThenCity() {
        System.out.println("\n==== History sorted by Name then HomeCity ====");
        List<Visitor> copy = new LinkedList<>(servedVisitorHistory);
        copy.sort((o1, o2) -> {
            int cmpName = o1.getName().compareTo(o2.getName());
            if (cmpName != 0) return cmpName;
            return o1.getHomeCity().compareTo(o2.getHomeCity());
        });
        for (Visitor v : copy) {
            System.out.println(v);
        }
    }

    /** Part5 abstract method: each subclass implement own rule whether can run cycle */
    public abstract boolean canRunCycle();

    // overload for part 1‑7 demo
    public void runCycle() {
        runCycle(null);
    }

    /** Part5 / Part8 run cycle, optionally update shared park‑wide counter */
    public void runCycle(ParkCounter counter) {
        if (!canRunCycle()) {
            System.out.println("[Cycle‑REFUSED] Attraction " + attractionName + " cannot run cycle now");
            return;
        }
        System.out.println("\n[Cycle‑START] Execute cycle for " + attractionName + " Thread:" + Thread.currentThread().getName());
        int takenVisitors = 0;
        while (takenVisitors < maxVisitorsPerCycle && !waitingQueue.isEmpty()) {
            Visitor v = getNextWaitingVisitor();
            addVisitorToHistory(v);
            takenVisitors++;
        }
        increaseCycleCount();
        if (counter != null) {
            counter.addVisitors(takenVisitors);
        }
        System.out.println("[Cycle‑COMPLETED] " + attractionName + ", took " + takenVisitors + " visitors, total cycles:" + totalCycleExecuted);
    }
}
