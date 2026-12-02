
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DeliveryHistory {

    private ParcelStatus status;
    private LocalDateTime dateTime;

    public DeliveryHistory(ParcelStatus status) {
        this.status = status;
        this.dateTime = LocalDateTime.now();
    }

    public DeliveryHistory(ParcelStatus status, LocalDateTime dateTime) {
        this.status = status;
        this.dateTime = dateTime;
    }

    public ParcelStatus getStatus() {
        return status;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void displayHistory() {
        DateTimeFormatter format =
            DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        System.out.println(status + " - " +
            dateTime.format(format));
    }
}
