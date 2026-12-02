
import java.time.LocalDateTime;
import java.util.ArrayList;

public class Parcel {

    private String trackingId;
    private String sender;
    private String receiver;
    private String address;

    private ParcelStatus status;
    private LocalDateTime registrationDate;

    private ArrayList<DeliveryHistory> history;

    // Constructor
    public Parcel(String id, String sender,
                  String receiver, String address) {

        this.trackingId = id;
        this.sender = sender;
        this.receiver = receiver;
        this.address = address;

        this.status = ParcelStatus.REGISTERED;
        this.registrationDate = LocalDateTime.now();

        history = new ArrayList<>();

        history.add(new DeliveryHistory(status));
    }

    // Getters
    public String getTrackingId() {
        return trackingId;
    }

    public String getSender() {
        return sender;
    }

    public String getReceiver() {
        return receiver;
    }

    public String getAddress() {
        return address;
    }

    public ParcelStatus getStatus() {
        return status;
    }

    public LocalDateTime getRegistrationDate() {
        return registrationDate;
    }

    public ArrayList<DeliveryHistory> getHistory() {
        return history;
    }

    // Update parcel status
    public void updateStatus(ParcelStatus newStatus) {

        status = newStatus;

        history.add(new DeliveryHistory(newStatus));
    }

    // Restore saved parcel data
    public void restoreData(
            LocalDateTime date,
            ArrayList<DeliveryHistory> savedHistory) {

        registrationDate = date;

        history.clear();
        history.addAll(savedHistory);

        if (!history.isEmpty()) {
            status = history.get(history.size() - 1).getStatus();
        }
    }

    // Display parcel details
    public void displayParcel() {

        System.out.println("\n----- PARCEL DETAILS -----");

        System.out.println("Tracking ID: " + trackingId);
        System.out.println("Sender: " + sender);
        System.out.println("Receiver: " + receiver);
        System.out.println("Address: " + address);
        System.out.println("Current Status: " + status);
        System.out.println("Registration Date: " + registrationDate);
    }

    // Display delivery history
    public void displayHistory() {

        System.out.println("\n----- DELIVERY HISTORY -----");

        for (DeliveryHistory h : history) {
            h.displayHistory();
        }
    }
}
