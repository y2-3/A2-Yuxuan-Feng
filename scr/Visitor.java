/**
 * Part1: Visitor class, implements Comparable for age‑based ordering
 */
public class Visitor implements Comparable<Visitor> {
    private final int visitorId;
    private final String name;
    private final int age;
    private final String homeCity;

    public Visitor(int visitorId, String name, int age, String homeCity) {
        this.visitorId = visitorId;
        this.name = name;
        this.age = age;
        this.homeCity = homeCity;
    }

    public int getVisitorId() {
        return visitorId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getHomeCity() {
        return homeCity;
    }

    /** Sort visitors by age (Part1 requirement) */
    @Override
    public int compareTo(Visitor other) {
        return Integer.compare(this.age, other.age);
    }

    /** Equality based only on visitorId, for Set distinct counting */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Visitor visitor = (Visitor) o;
        return visitorId == visitor.visitorId;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(visitorId);
    }

    @Override
    public String toString() {
        return "Visitor{ID:" + visitorId + ", Name='" + name + "', Age=" + age + ", HomeCity='" + homeCity + "'}";
    }
}
