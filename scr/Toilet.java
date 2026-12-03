/**
 * Part2: Toilet implements Inspectable, NOT an Attraction
 */
public class Toilet implements Inspectable {
    private final int toiletId;
    private boolean closedForInspection;

    public Toilet(int toiletId) {
        this.toiletId = toiletId;
        closedForInspection = false;
    }

    @Override
    public void startInspection() {
        closedForInspection = true;
        System.out.println("[Toilet " + toiletId + "] Inspection start, closed");
    }

    @Override
    public void finishInspection(boolean inspectionResult) {
        closedForInspection = false;
        System.out.println("[Toilet " + toiletId + "] Inspection finish pass=" + inspectionResult + ", reopened");
    }

    @Override
    public boolean isClosedForInspection() {
        return closedForInspection;
    }
}
