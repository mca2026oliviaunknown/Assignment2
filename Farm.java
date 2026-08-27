/*
 * MULTILEVEL INHERITANCE 
 */
/**
     * Creates a farm.
     *
     * @param farmName name of the farm
     */
public class Farm {
    private String farmName;

    public Farm(String farmName) {
        this.farmName = farmName;
    }

    public void showFarm() {
        System.out.println("Farm Name: " + farmName);
    }
}
