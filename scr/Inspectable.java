/**
 * Part2 Interface: contract for anything that can receive safety inspection
 * Ride implements, Toilet implements, Show DOES NOT implement
 */
public interface Inspectable {
    void startInspection();
    void finishInspection(boolean inspectionResult);
    boolean isClosedForInspection();
}
