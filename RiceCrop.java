/*
 * HIERARCHICAL INHERITANCE 
 */
/**
     * Creates a rice crop.
     *
     * @param cropName name of the rice crop
     */
public class RiceCrop extends Crop {


    public RiceCrop(String cropName) {
        super(cropName);
    }

    public void showRiceDetails() {
        System.out.println(getCropName() + " is cultivated in water-rich paddy fields.");
    }
}
