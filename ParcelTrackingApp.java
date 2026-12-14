import java.awt.*;
import java.awt.event.*;
import java.util.HashMap;
import java.util.Map;

class Parcel {
    private String trackingId;
    private String status;
    private String sender;
    private String receiver;
    private String currentLocation;

    public Parcel(String trackingId, String sender, String receiver) {
        this.trackingId = trackingId;
        this.status = "Dispatched";  // Default status when created
        this.sender = sender;
        this.receiver = receiver;
        this.currentLocation = "Warehouse"; // Starting point
    }

    public String getTrackingId() {
        return trackingId;
    }

    public String getStatus() {
        return status;
    }

    public void updateStatus(String newStatus) {
        this.status = newStatus;
    }

    public String getCurrentLocation() {
        return currentLocation;
    }

    public void updateLocation(String newLocation) {
        this.currentLocation = newLocation;
    }

    @Override
    public String toString() {
        return "Tracking ID: " + trackingId + "\nStatus: " + status + "\nSender: " + sender +
                "\nReceiver: " + receiver + "\nCurrent Location: " + currentLocation;
    }
}

class ParcelTrackingSystem {
    private Map<String, Parcel> parcelDatabase = new HashMap<>();

    public void addParcel(Parcel parcel) {
        parcelDatabase.put(parcel.getTrackingId(), parcel);
    }

    public Parcel getParcel(String trackingId) {
        return parcelDatabase.get(trackingId);
    }
}

public class ParcelTrackingApp extends Frame {
    private ParcelTrackingSystem trackingSystem;

    public ParcelTrackingApp() {
        trackingSystem = new ParcelTrackingSystem();
        createUI();
    }

    private void createUI() {
        setTitle("Parcel Tracking System");
        setSize(400, 400);
        setLayout(new FlowLayout());
        setResizable(false);

        Button addParcelButton = new Button("Add Parcel");
        Button trackParcelButton = new Button("Track Parcel");
        Button updateStatusButton = new Button("Update Status");
        Button updateLocationButton = new Button("Update Location");

        add(addParcelButton);
        add(trackParcelButton);
        add(updateStatusButton);
        add(updateLocationButton);

        addParcelButton.addActionListener(e -> openAddParcelWindow());
        trackParcelButton.addActionListener(e -> openTrackParcelWindow());
        updateStatusButton.addActionListener(e -> openUpdateStatusWindow());
        updateLocationButton.addActionListener(e -> openUpdateLocationWindow());

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                System.exit(0);
            }
        });
    }

    private void openAddParcelWindow() {
        Frame addParcelFrame = new Frame("Add Parcel");
        addParcelFrame.setSize(300, 300);
        addParcelFrame.setLayout(new GridLayout(5, 2));

        Label trackingIdLabel = new Label("Tracking ID:");
        Label senderLabel = new Label("Sender:");
        Label receiverLabel = new Label("Receiver:");

        TextField trackingIdField = new TextField();
        TextField senderField = new TextField();
        TextField receiverField = new TextField();

        Button addButton = new Button("Add");
        Label resultLabel = new Label();

        addParcelFrame.add(trackingIdLabel);
        addParcelFrame.add(trackingIdField);
        addParcelFrame.add(senderLabel);
        addParcelFrame.add(senderField);
        addParcelFrame.add(receiverLabel);
        addParcelFrame.add(receiverField);
        addParcelFrame.add(addButton);
        addParcelFrame.add(resultLabel);

        addButton.addActionListener(e -> {
            String trackingId = trackingIdField.getText();
            String sender = senderField.getText();
            String receiver = receiverField.getText();
            if (!trackingId.isEmpty() && !sender.isEmpty() && !receiver.isEmpty()) {
                Parcel parcel = new Parcel(trackingId, sender, receiver);
                trackingSystem.addParcel(parcel);
                resultLabel.setText("Parcel added successfully!");
            } else {
                resultLabel.setText("All fields are required.");
            }
        });

        addParcelFrame.setVisible(true);
    }

    private void openTrackParcelWindow() {
        Frame trackParcelFrame = new Frame("Track Parcel");
        trackParcelFrame.setSize(300, 300);
        trackParcelFrame.setLayout(new GridLayout(3, 1));

        TextField trackingIdField = new TextField();
        Button trackButton = new Button("Track");
        TextArea resultArea = new TextArea();

        trackParcelFrame.add(new Label("Enter Tracking ID:"));
        trackParcelFrame.add(trackingIdField);
        trackParcelFrame.add(trackButton);
        trackParcelFrame.add(resultArea);

        trackButton.addActionListener(e -> {
            String trackingId = trackingIdField.getText();
            Parcel parcel = trackingSystem.getParcel(trackingId);
            if (parcel != null) {
                resultArea.setText(parcel.toString());
            } else {
                resultArea.setText("Parcel not found!");
            }
        });

        trackParcelFrame.setVisible(true);
    }

    private void openUpdateStatusWindow() {
        Frame updateStatusFrame = new Frame("Update Status");
        updateStatusFrame.setSize(300, 300);
        updateStatusFrame.setLayout(new GridLayout(3, 2));

        Label trackingIdLabel = new Label("Tracking ID:");
        TextField trackingIdField = new TextField();
        Label statusLabel = new Label("New Status:");
        TextField statusField = new TextField();
        Button updateButton = new Button("Update");
        Label resultLabel = new Label();

        updateStatusFrame.add(trackingIdLabel);
        updateStatusFrame.add(trackingIdField);
        updateStatusFrame.add(statusLabel);
        updateStatusFrame.add(statusField);
        updateStatusFrame.add(updateButton);
        updateStatusFrame.add(resultLabel);

        updateButton.addActionListener(e -> {
            String trackingId = trackingIdField.getText();
            String status = statusField.getText();
            Parcel parcel = trackingSystem.getParcel(trackingId);
            if (parcel != null) {
                parcel.updateStatus(status);
                resultLabel.setText("Status updated!");
            } else {
                resultLabel.setText("Parcel not found!");
            }
        });

        updateStatusFrame.setVisible(true);
    }

    private void openUpdateLocationWindow() {
        Frame updateLocationFrame = new Frame("Update Location");
        updateLocationFrame.setSize(300, 300);
        updateLocationFrame.setLayout(new GridLayout(3, 2));

        Label trackingIdLabel = new Label("Tracking ID:");
        TextField trackingIdField = new TextField();
        Label locationLabel = new Label("New Location:");
        TextField locationField = new TextField();
        Button updateButton = new Button("Update");
        Label resultLabel = new Label();

        updateLocationFrame.add(trackingIdLabel);
        updateLocationFrame.add(trackingIdField);
        updateLocationFrame.add(locationLabel);
        updateLocationFrame.add(locationField);
        updateLocationFrame.add(updateButton);
        updateLocationFrame.add(resultLabel);

        updateButton.addActionListener(e -> {
            String trackingId = trackingIdField.getText();
            String location = locationField.getText();
            Parcel parcel = trackingSystem.getParcel(trackingId);
            if (parcel != null) {
                parcel.updateLocation(location);
                resultLabel.setText("Location updated!");
            } else {
                resultLabel.setText("Parcel not found!");
            }
        });

        updateLocationFrame.setVisible(true);
    }

    public static void main(String[] args) {
        ParcelTrackingApp app = new ParcelTrackingApp();
        app.setVisible(true);
    }
}