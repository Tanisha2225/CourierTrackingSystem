
import java.util.*;
import java.io.*;
import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.Base64;

public class ParcelManager {

    private ArrayList<Parcel> parcels = new ArrayList<>();

    private HashMap<String, Parcel> trackingMap =
            new HashMap<>();

    private final String FILE_NAME = "parcels.txt";

    // Encode data before saving
    private String encode(String value) {

        return Base64.getEncoder().encodeToString(
                value.getBytes(StandardCharsets.UTF_8));
    }

    // Decode saved data
    private String decode(String value) {

        return new String(
                Base64.getDecoder().decode(value),
                StandardCharsets.UTF_8);
    }

    // Generate unique tracking ID
    public String generateTrackingId() {

        String id;

        do {
            id = "CP" + UUID.randomUUID()
                    .toString()
                    .substring(0, 8)
                    .toUpperCase();

        } while (trackingMap.containsKey(id));

        return id;
    }

    // Register new parcel
    public void registerParcel(String sender,
                               String receiver,
                               String address) {

        String id = generateTrackingId();

        Parcel p = new Parcel(
                id, sender, receiver, address);

        parcels.add(p);

        trackingMap.put(id, p);

        saveData();

        System.out.println("\nParcel Registered Successfully!");
        System.out.println("Your Tracking ID: " + id);
    }

    // View all parcels
    public void viewAllParcels() {

        if (parcels.isEmpty()) {

            System.out.println("No Parcels Available!");
            return;
        }

        for (Parcel p : parcels) {
            p.displayParcel();
        }
    }

    // Search parcel using tracking ID
    public Parcel searchParcel(String id) {

        return trackingMap.get(id.toUpperCase());
    }

    // Update parcel status
    public void updateParcel(String id,
                             ParcelStatus newStatus) {

        Parcel p = searchParcel(id);

        if (p == null) {

            System.out.println("Parcel Not Found!");
            return;
        }

        if (p.getStatus() == ParcelStatus.DELIVERED) {

            System.out.println("Parcel Already Delivered!");
            return;
        }

        p.updateStatus(newStatus);

        saveData();

        System.out.println("Status Updated Successfully!");
    }

    // Save all parcel data in file
    public void saveData() {

        try (PrintWriter writer =
                new PrintWriter(new FileWriter(FILE_NAME))) {

            for (Parcel p : parcels) {

                StringBuilder historyData =
                        new StringBuilder();

                for (DeliveryHistory h : p.getHistory()) {

                    if (historyData.length() > 0) {
                        historyData.append(",");
                    }

                    historyData.append(h.getStatus())
                            .append("@")
                            .append(h.getDateTime());
                }

                writer.println(
                        p.getTrackingId() + "|" +
                        encode(p.getSender()) + "|" +
                        encode(p.getReceiver()) + "|" +
                        encode(p.getAddress()) + "|" +
                        p.getStatus() + "|" +
                        p.getRegistrationDate() + "|" +
                        historyData
                );
            }

        } catch (IOException e) {

            System.out.println("Error Saving Data!");
        }
    }

    // Load saved parcel data
    public void loadData() {

        if (!Files.exists(Paths.get(FILE_NAME))) {
            return;
        }

        try (BufferedReader reader =
                Files.newBufferedReader(
                        Paths.get(FILE_NAME),
                        StandardCharsets.UTF_8)) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split("\\|", -1);

                if (data.length != 7) {
                    continue;
                }

                try {

                    // Create parcel object
                    Parcel p = new Parcel(
                            data[0],
                            decode(data[1]),
                            decode(data[2]),
                            decode(data[3])
                    );

                    // Restore delivery history
                    ArrayList<DeliveryHistory> savedHistory =
                            new ArrayList<>();

                    String[] entries = data[6].split(",");

                    for (String entry : entries) {

                        String[] parts = entry.split("@", 2);

                        if (parts.length == 2) {

                            DeliveryHistory h =
                                    new DeliveryHistory(
                                            ParcelStatus.valueOf(parts[0]),
                                            LocalDateTime.parse(parts[1])
                                    );

                            savedHistory.add(h);
                        }
                    }

                    // Restore original registration date
                    p.restoreData(
                            LocalDateTime.parse(data[5]),
                            savedHistory
                    );

                    // Avoid duplicate records
                    if (trackingMap.containsKey(p.getTrackingId())) {
                        continue;
                    }

                    parcels.add(p);

                    trackingMap.put(
                            p.getTrackingId(), p);

                } catch (Exception e) {

                    System.out.println(
                            "Skipping invalid parcel record.");
                }
            }

        } catch (IOException e) {

            System.out.println("Error Loading Data!");
        }
    }
}
