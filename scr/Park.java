import java.io.*;
import java.util.*;

/**
 * Part6: Park manages collection of attractions, HashMap fast lookup by id
 * Part7 save / restore park state to text file, handle IO errors and corrupted lines gracefully
 */
public class Park {
    private Map<Integer, Attraction> attractionMap;
    public static final String FILE_NAME = "park_data.txt";

    public Park() {
        attractionMap = new HashMap<>();
    }

    public void registerAttraction(Attraction attraction) {
        attractionMap.put(attraction.getAttractionId(), attraction);
        System.out.println("[Park‑REGISTER] Attraction ID:" + attraction.getAttractionId() + " Name:" + attraction.getAttractionName());
    }

    public Attraction getAttractionById(int id) {
        Attraction att = attractionMap.get(id);
        if (att != null) {
            System.out.println("[Park‑LOOKUP] Found attraction id=" + id);
        } else {
            System.out.println("[Park‑LOOKUP] Attraction id=" + id + " NOT FOUND");
        }
        return att;
    }

    public void printEachAttractionSeatReport() {
        System.out.println("\n==== Park Attraction Seat Report ====");
        for (Map.Entry<Integer, Attraction> entry : attractionMap.entrySet()) {
            Attraction a = entry.getValue();
            int seatsServed = a.servedVisitorHistory.size();
            System.out.printf("ID %d | %s | total seats served: %d%n",
                    a.getAttractionId(), a.getAttractionName(), seatsServed);
        }
    }

    /** Part6 count distinct visitors across all attractions (HashSet uses Visitor equals/hashCode) */
    public int getDistinctVisitorCount() {
        Set<Visitor> distinctVisitors = new HashSet<>();
        for (Attraction a : attractionMap.values()) {
            distinctVisitors.addAll(a.servedVisitorHistory);
        }
        return distinctVisitors.size();
    }

    public Collection<Attraction> getAllAttractions() {
        return attractionMap.values();
    }

    //==================== PART7 Save park to text file ====================
    public void saveParkToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Attraction att : attractionMap.values()) {
                Staff op = att.getOperator();
                String type;
                if (att instanceof Ride) type = "RIDE";
                else if (att instanceof Show) type = "SHOW";
                else type = "UNKNOWN";

                int opId = (op != null) ? op.getStaffId() : -1;
                writer.printf("ATTRACTION,%s,%d,%s,%d,%d,%d%n",
                        type,
                        att.getAttractionId(),
                        att.getAttractionName(),
                        att.getMaxVisitorsPerCycle(),
                        att.getTotalCycleExecuted(),
                        opId);

                for (Visitor v : att.waitingQueue) {
                    writer.printf("QUEUE,%d,%s,%d,%s%n",
                            v.getVisitorId(), v.getName(), v.getAge(), v.getHomeCity());
                }
                for (Visitor v : att.servedVisitorHistory) {
                    writer.printf("HISTORY,%d,%s,%d,%s%n",
                            v.getVisitorId(), v.getName(), v.getAge(), v.getHomeCity());
                }
            }
            System.out.println("[PART7‑SUCCESS] Park data saved to " + FILE_NAME);
        } catch (IOException e) {
            System.out.println("[PART7‑ERROR] Failed to save file: " + e.getMessage());
        }
    }

    //==================== PART7 Load park from file, handle missing/corrupted file ====================
    public void loadParkFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            System.out.println("[PART7‑WARNING] File " + FILE_NAME + " does NOT exist, skip loading.");
            return;
        }
        attractionMap.clear();
        int badLineCount = 0;
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            Attraction currentAttraction = null;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isBlank()) continue;
                String[] parts = line.split(",", -1);
                try {
                    if (parts[0].equals("ATTRACTION")) {
                        if (parts.length < 7) throw new IllegalArgumentException("Insufficient columns");
                        String type = parts[1];
                        int aid = Integer.parseInt(parts[2]);
                        String aname = parts[3];
                        int maxCycle = Integer.parseInt(parts[4]);
                        if (type.equals("RIDE")) {
                            currentAttraction = new Ride(aid, aname, maxCycle);
                        } else if (type.equals("SHOW")) {
                            currentAttraction = new Show(aid, aname, maxCycle);
                        } else {
                            throw new IllegalArgumentException("Unknown attraction type");
                        }
                        attractionMap.put(aid, currentAttraction);
                    } else if (parts[0].equals("QUEUE") && currentAttraction != null) {
                        if (parts.length < 5) throw new IllegalArgumentException("Bad queue record");
                        int vid = Integer.parseInt(parts[1]);
                        String vname = parts[2];
                        int vage = Integer.parseInt(parts[3]);
                        String city = parts[4];
                        Visitor v = new Visitor(vid, vname, vage, city);
                        currentAttraction.waitingQueue.offer(v);
                    } else if (parts[0].equals("HISTORY") && currentAttraction != null) {
                        if (parts.length < 5) throw new IllegalArgumentException("Bad history record");
                        int vid = Integer.parseInt(parts[1]);
                        String vname = parts[2];
                        int vage = Integer.parseInt(parts[3]);
                        String city = parts[4];
                        Visitor v = new Visitor(vid, vname, vage, city);
                        currentAttraction.servedVisitorHistory.add(v);
                    }
                } catch (Exception ex) {
                    badLineCount++;
                    System.out.println("[PART7‑WARNING] Skipping corrupted line: " + line + " | reason: " + ex.getMessage());
                }
            }
            System.out.println("[PART7‑SUCCESS] Load completed. Skipped bad lines: " + badLineCount);
        } catch (IOException e) {
            System.out.println("[PART7‑ERROR] Cannot read file: " + e.getMessage());
        }
    }
}
