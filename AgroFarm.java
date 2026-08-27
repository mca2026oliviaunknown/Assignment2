/*
 * MULTILEVEL INHERITANCE 
 * builds on Farm, so this class has access to methods from both ancestors.
 */
public class AgroFarm extends OrganicFarm {
    private String visitorActivity;

    public AgroFarm(String farmName, String certification, String visitorActivity) {
        super(farmName, certification);
        this.visitorActivity = visitorActivity;
    }

    public void showAgroTourismDetails() {
        System.out.println("Visitor Activity: " + visitorActivity);
    }
}
