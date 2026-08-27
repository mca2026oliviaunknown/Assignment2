/*
 * MULTIPLE INHERITANCE
 * 
 * 
 */
/**
     * Creates a smart farm tour.
     *
     * @param location farm tour location
     */
public class SmartFarmTour implements TourismActivity, AgricultureActivity {
    private String location;
/**
     * Creates a smart farm tour.
     *
     * @param location farm tour location
     */
    public SmartFarmTour(String location) {
        this.location = location;
    }

    @Override
    public void showTourismActivity() {
        System.out.println("Tourism Activity: Guided visit to " + location + ".");
    }

    @Override
    public void showAgricultureActivity() {
        System.out.println("Agriculture Activity: Visitors learn about spices, irrigation, and composting.");
    }

    public void displayCombinedTour() {
        System.out.println("Smart Farm Tour: A tourism experience combined with practical farm learning.");
    }
}
