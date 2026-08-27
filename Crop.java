/*
 * HIERARCHICAL INHERITANCE
 */
/**
     * Creates a farm.
     *
     * @param cropName name of the crop
     */
public class Crop {
    private String cropName;

    
    public Crop(String cropName) {
        this.cropName = cropName;
    }

    public void grow() {
        System.out.println("Growing Crop: " + cropName);
    }

    public String getCropName() {
        return cropName;
    }
}
