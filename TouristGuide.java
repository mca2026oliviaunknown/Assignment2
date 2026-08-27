/*
 * Demonstration for SINGLE INHERITANCE.
 * This class inherits from tourism service.
 * 
 */
 /**
     * Creates a tourist guide.
     *
     * @param serviceName name of the tourism service
     * @param guideName name of the guide
     * @param language 
     * @param rating
     * @param durationHours
     */
public class TouristGuide extends TourismService {
    private String guideName;
    private String language;
    private double rating;
    private int durationHours;


    public TouristGuide(String serviceName, String guideName,
                        String language, double rating, int durationHours) {
        super(serviceName);
        this.guideName = guideName;
        this.language = language;
        this.rating = rating;
        this.durationHours = durationHours;
    }

    public void conductTour() {
        System.out.println("Guide Name: " + guideName);
        System.out.println("Language: " + language);
        System.out.println("Guide Rating: " + rating + " / 5");
        System.out.println("Tour Duration: " + durationHours + " hours");
        System.out.println("The guide is conducting a heritage and local culture tour.");
    }

    public void calculateGuideFee() {
        double fee = durationHours * 500;

        System.out.println("Guide Fee: Rs. " + fee);
    }
}

    
   





    