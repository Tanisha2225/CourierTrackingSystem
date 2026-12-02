
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static ParcelManager manager = new ParcelManager();

    public static void main(String[] args) {

        manager.loadData();

        int choice;

        do {

            System.out.println("\n================================");
            System.out.println(" COURIER AND PARCEL TRACKING ");
            System.out.println("================================");

            System.out.println("1. Register New Parcel");
            System.out.println("2. View All Parcels");
            System.out.println("3. Search Parcel");
            System.out.println("4. Update Parcel Status");
            System.out.println("5. View Delivery History");
            System.out.println("6. Exit");

            System.out.print("\nEnter Your Choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        register();
                        break;

                    case 2:
                        manager.viewAllParcels();
                        break;

                    case 3:
                        search();
                        break;

                    case 4:
                        update();
                        break;

                    case 5:
                        history();
                        break;

                    case 6:
                        manager.saveData();
                        System.out.println("Thank You!");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid number!");
                choice = 0;
            }

        } while (choice != 6);

        sc.close();
    }

    // Register parcel
    static void register() {

        System.out.print("Enter Sender Name: ");
        String sender = sc.nextLine().trim();

        System.out.print("Enter Receiver Name: ");
        String receiver = sc.nextLine().trim();

        System.out.print("Enter Delivery Address: ");
        String address = sc.nextLine().trim();

        if (sender.isEmpty() || receiver.isEmpty()
                || address.isEmpty()) {

            System.out.println("All details are required!");
            return;
        }

        manager.registerParcel(sender, receiver, address);
    }

    // Search parcel
    static void search() {

        System.out.print("Enter Tracking ID: ");

        String id = sc.nextLine().trim();

        Parcel p = manager.searchParcel(id);

        if (p != null) {
            p.displayParcel();
        } else {
            System.out.println("Parcel Not Found!");
        }
    }

    // Update status
    static void update() {

        System.out.print("Enter Tracking ID: ");

        String id = sc.nextLine().trim();

        Parcel p = manager.searchParcel(id);

        if (p == null) {
            System.out.println("Parcel Not Found!");
            return;
        }

        System.out.println("\nSelect New Status:");

        System.out.println("1. Picked Up");
        System.out.println("2. In Transit");
        System.out.println("3. Out for Delivery");
        System.out.println("4. Delivered");

        System.out.print("Enter Choice: ");

        try {

            int c = Integer.parseInt(sc.nextLine());

            ParcelStatus status;

            switch (c) {

                case 1:
                    status = ParcelStatus.PICKED_UP;
                    break;

                case 2:
                    status = ParcelStatus.IN_TRANSIT;
                    break;

                case 3:
                    status = ParcelStatus.OUT_FOR_DELIVERY;
                    break;

                case 4:
                    status = ParcelStatus.DELIVERED;
                    break;

                default:
                    System.out.println("Invalid Status!");
                    return;
            }

            manager.updateParcel(id, status);

        } catch (NumberFormatException e) {

            System.out.println("Enter a valid number!");
        }
    }

    // Show delivery history
    static void history() {

        System.out.print("Enter Tracking ID: ");

        String id = sc.nextLine().trim();

        Parcel p = manager.searchParcel(id);

        if (p != null) {
            p.displayHistory();
        } else {
            System.out.println("Parcel Not Found!");
        }
    }
}
