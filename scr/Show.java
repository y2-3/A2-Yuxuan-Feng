/**
 * Part2: Show is Attraction, DOES NOT implement Inspectable
 * Rule for canRunCycle(): ONLY need operator, can run with empty queue (empty‑house performance)
 */
public class Show extends Attraction {
    public Show(int attractionId, String attractionName, int maxVisitorsPerCycle) {
        super(attractionId, attractionName, maxVisitorsPerCycle);
    }

    /** Part5 rule for Show: only need assigned operator; queue can be empty */
    @Override
    public boolean canRunCycle() {
        return getOperator() != null;
    }
}
