/**
 * Part1: Staff, can perform inspection on any Inspectable object
 */
public class Staff {
    private final int staffId;
    private final String name;
    private final int age;
    private final String jobPosition;

    public Staff(int staffId, String name, int age, String jobPosition) {
        this.staffId = staffId;
        this.name = name;
        this.age = age;
        this.jobPosition = jobPosition;
    }

    public int getStaffId() {
        return staffId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getJobPosition() {
        return jobPosition;
    }

    /** Part2: inspect anything implements Inspectable (Ride / Toilet) */
    public void performInspection(Inspectable item) {
        System.out.println("\n[Staff " + this.getName() + "] Starting safety inspection");
        item.startInspection();
        boolean passResult = true;
        item.finishInspection(passResult);
        System.out.println("[Staff " + this.getName() + "] Safety inspection completed");
    }

    @Override
    public String toString() {
        return "Staff{ID:" + staffId + ", Name='" + name + "', Age=" + age + ", Position='" + jobPosition + "'}";
    }
}
