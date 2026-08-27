/**
 * Parent class for SINGLE INHERITANCE.
 * Creates a tourism service class
 *  @param serviceName name of the tourism service
 */
public class TourismService {
    private String serviceName;

    public TourismService(String serviceName) {
        this.serviceName = serviceName;
    }

    public void displayService() {
        System.out.println("Tourism Service: " + serviceName);
    }
}



