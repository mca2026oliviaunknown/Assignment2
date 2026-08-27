/*
 * MULTILEVEL INHERITANCE
 */
public class OrganicFarm extends Farm {
    private String certification;

    public OrganicFarm(String farmName, String certification) {
        super(farmName);
        this.certification = certification;
    }

    public void showOrganicDetails() {
        System.out.println("Organic Certification: " + certification);
    }
}
