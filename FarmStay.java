/*
 * HYBRID INHERITANCE 
 * 
 * 
 */
class FarmStay extends Resort
        implements BookingService, SustainablePractice {

    private String farmStayFeature;
    private int availableRooms;
    private boolean breakfastIncluded;

    public FarmStay(String resortName, String farmStayFeature,
                          int availableRooms, boolean breakfastIncluded) {
        super(resortName);
        this.farmStayFeature = farmStayFeature;
        this.availableRooms = availableRooms;
        this.breakfastIncluded = breakfastIncluded;
    }

    public void showFarmStay() {
        System.out.println("Farm-Stay Feature: " + farmStayFeature);
        System.out.println("Available Rooms: " + availableRooms);
        System.out.println("Breakfast Included: Yes");
    }

    @Override
    public void acceptBooking() {
        if (availableRooms > 0) {
            availableRooms--;

            System.out.println("Booking confirmed successfully.");
            System.out.println("Booking ID: 00098765");
            System.out.println("Rooms remaining: " + availableRooms);
        } else {
            System.out.println("Sorry, no rooms are available.");
        }
    }

    @Override
    public void showSustainability() {
        System.out.println("Sustainability practices:");
        System.out.println("- Rainwater harvesting");
        System.out.println("- Composting food waste");
    }
}