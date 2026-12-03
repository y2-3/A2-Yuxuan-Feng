/**
 * Part2: Ride is Attraction AND implements Inspectable
 * Rule for canRunCycle(): has operator, queue NOT empty, NOT closed for inspection
 */
public class Ride extends Attraction implements Inspectable {
    private boolean closedForInspection;

    public Ride(int attractionId, String attractionName, int maxVisitorsPerCycle) {
        super(attractionId, attractionName, maxVisitorsPerCycle);
        closedForInspection = false;
    }

    @Override
    public void startInspection() {
        closedForInspection = true;
        System.out.println("[Ride " + getAttractionName() + "] Inspection START, ride CLOSED");
    }

    @Override
    public void finishInspection(boolean inspectionResult) {
        closedForInspection = false;
        System.out.println("[Ride " + getAttractionName() + "] Inspection finish pass=" + inspectionResult + ", reopened");
    }

    @Override
    public boolean isClosedForInspection() {
        return closedForInspection;
    }

    /** Part5 rule for Ride: operator present, queue not empty, NOT under inspection */
    @Override
    public boolean canRunCycle() {
        return getOperator() != null && !waitingQueue.isEmpty() && !closedForInspection;
    }
}
