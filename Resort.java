/*
 * HYBRID INHERITANCE  */

/**
     * Creates an eco resort.
     *
     * @param resortName name of the resort
     */
public class Resort {
    private String resortName;

    public Resort(String resortName) {
        this.resortName = resortName;
    }

    public void showResort() {
        System.out.println("Eco Resort: " + resortName);
    }
}
