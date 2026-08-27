import java.util.Scanner;

/** 
 * 
 *  this class is the main method from where all the classes are called by making ojects of each class..
 * A menu-driven  program to show differnet inheritance types.
 * using Tourism and Agriculture domain s.
 *
 * @author Olivia
 * @version 1.0
 */
public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            printMenu();

            while (!scanner.hasNextInt()) {
                System.out.print("Enter mumber from 1 to 6: ");
                scanner.next();
            }

            choice = scanner.nextInt();

            switch (choice) {
                case 1 -> demonstrateSingleInheritance();
                case 2 -> demonstrateMultipleInheritance();
                case 3 -> demonstrateMultilevelInheritance();
                case 4 -> demonstrateHierarchicalInheritance();
                case 5 -> demonstrateHybridInheritance();
                case 6 -> System.out.println("Bye!");
                default -> System.out.println("Choose a number between 1 and 6.");
            }

        } while (choice != 6);

        scanner.close();
    }

    private static void printMenu() {
        System.out.println();
        System.out.println(" TOURISM AND AGRICULTURE INHERITANCE DEMO");
        System.out.println();
        System.out.println("1. Single Inheritance");
        System.out.println("2. Multiple Inheritance using Interfaces");
        System.out.println("3. Multilevel Inheritance");
        System.out.println("4. Hierarchical Inheritance");
        System.out.println("5. Hybrid Inheritance");
        System.out.println("6. Exit");
        System.out.print("Enter your choice: ");
    }

    // Uses classes from TourismService class and TouristGuide class
    public static void demonstrateSingleInheritance() {
        System.out.println(" Single Inheritance");

        TouristGuide guide = new TouristGuide("Goa Heritage Tour", "Wolverine","English, Hindi and Konkani",4.8,2);

        guide.displayService();
        guide.conductTour();
    }

    // Uses classes/interfaces from SmartFarmTour class, TourismActivity class,
    // AgricultureActivity class
    public static void demonstrateMultipleInheritance() {
        System.out.println(" Multiple Inheritance using Interfaces ");

        SmartFarmTour smartFarmTour = new SmartFarmTour(" Ella Spice Plantation");

        smartFarmTour.showTourismActivity();
        smartFarmTour.showAgricultureActivity();
        smartFarmTour.displayCombinedTour();
    }

    public static void demonstrateMultilevelInheritance() {
        System.out.println(" Multilevel Inheritance ");

        AgroFarm farm = new AgroFarm(
                "Green House",
                "Organic Certified",
                "Visitors can harvest vegetables and feed farm animals"
        );

        farm.showFarm();
        farm.showOrganicDetails();
        farm.showAgroTourismDetails();
    }

    
    public static void demonstrateHierarchicalInheritance() {
        System.out.println(" Hierarchical Inheritance ");

        RiceCrop rice = new RiceCrop("Goa Red Rice");
        SpiceCrop spice = new SpiceCrop("Black Pepper");

        rice.grow();
        rice.showRiceDetails();

        System.out.println();

        spice.grow();
        spice.showSpiceDetails();
    }


    public static void demonstrateHybridInheritance() {
        System.out.println(" Hybrid Inheritance ");

        FarmStay resort = new FarmStay(
                "Palms and Sands Resort",
                "Stay in villas beside an organic coconut farm",
                5,true
        );

        resort.showResort();
        resort.showFarmStay();
        resort.acceptBooking();
        resort.showSustainability();
    }
}
