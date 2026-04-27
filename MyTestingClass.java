import java.util.Random;

public class MyTestingClass {
    private int id;
    private String name;

    public MyTestingClass(int id, String name) {
        this.id = id;
        this.name = name;
    }

    /**
     * Custom hashCode using polynomial rolling hash.
     * Combines id and each character of name with prime multipliers
     * to achieve a uniform distribution across buckets.
     * Does NOT use Objects.hash() or any default hashing methods.
     */
    @Override
    public int hashCode() {
        int hash = 17;
        hash = hash * 31 + id;
        for (int i = 0; i < name.length(); i++) {
            hash = hash * 31 + name.charAt(i);
        }
        return Math.abs(hash);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof MyTestingClass)) return false;
        MyTestingClass other = (MyTestingClass) obj;
        return this.id == other.id && this.name.equals(other.name);
    }

    @Override
    public String toString() {
        return "MyTestingClass{id=" + id + ", name='" + name + "'}";
    }
}
