
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;

class ParkingException extends Exception {

    private static final long serialVersionUID = 1L;

    public ParkingException(String message) {
        super(message);
    }
}

abstract class User {

    private final String userId;
    private String name;
    private String contactDetails;

    public User(String userId, String name, String contactDetails) {
        this.userId = userId;
        this.name = name;
        this.contactDetails = contactDetails;
    }

    public String getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getContactDetails() {
        return contactDetails;
    }

    public void updateDetails(String name, String contactDetails) {
        this.name = name;
        this.contactDetails = contactDetails;
    }

    public String getDetails() {
        return userId + " - " + name + " (" + getUserType() + ")";
    }

    public abstract String getUserType();

    public abstract String displayDetails();

    @Override
    public String toString() {
        return name + " (" + getUserType() + ")";
    }
}

@SuppressWarnings("unused")
class Student extends User {

    private final String studentNumber;

    public Student(String userId, String name, String contactDetails, String studentNumber) {
        super(userId, name, contactDetails);
        this.studentNumber = studentNumber;
    }

    @Override
    public String getUserType() {
        return "Student";
    }

    @Override
    public String displayDetails() {
        return getDetails() + " | Student No.: " + studentNumber + " | Contact: " + getContactDetails();
    }
}

class Employee extends User {

    private final String employeeId;

    public Employee(String userId, String name, String contactDetails, String employeeId) {
        super(userId, name, contactDetails);
        this.employeeId = employeeId;
    }

    @Override
    public String getUserType() {
        return "Employee";
    }

    @Override
    public String displayDetails() {
        return getDetails() + " | Employee ID: " + employeeId + " | Contact: " + getContactDetails();
    }
}

class GeneralUser extends User {

    public GeneralUser(String userId, String name, String contactDetails) {
        super(userId, name, contactDetails);
    }

    @Override
    public String getUserType() {
        return "User";
    }

    @Override
    public String displayDetails() {
        return getDetails() + " | Contact: " + getContactDetails();
    }
}

abstract class Vehicle {

    private final String plateNumber;
    private final String vehicleType;
    private final User owner;
    private final String makeBrand;

    public Vehicle(String plateNumber, String vehicleType, User owner, String makeBrand) {
        this.plateNumber = plateNumber;
        this.vehicleType = vehicleType;
        this.owner = owner;
        this.makeBrand = makeBrand;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public User getOwner() {
        return owner;
    }

    public String getMakeBrand() {
        return makeBrand;
    }

    public abstract String displayVehicleType();

    @Override
    public String toString() {
        return plateNumber + " - " + owner.getName() + " (" + vehicleType + ")";
    }
}

class Car extends Vehicle {

    public Car(String plateNumber, User owner, String makeBrand) {
        super(plateNumber, "Car", owner, makeBrand);
    }

    @Override
    public String displayVehicleType() {
        return "Car";
    }

}

class Motorcycle extends Vehicle {

    public Motorcycle(String plateNumber, User owner, String makeBrand) {
        super(plateNumber, "Motorcycle", owner, makeBrand);
    }

    @Override
    public String displayVehicleType() {
        return "Motorcycle";
    }

}

class ParkingSlot {

    public enum Status {
        AVAILABLE("Available"), RESERVED("Reserved"), OCCUPIED("Occupied");

        private final String label;

        Status(String label) {
            this.label = label;
        }

        public String getLabel() {
            return label;
        }
    }

    private final String slotNumber;
    private final String slotType;      // "Car" or "Motorcycle"
    private Status status;

    public ParkingSlot(String slotNumber, String slotType) {
        this.slotNumber = slotNumber;
        this.slotType = slotType;
        this.status = Status.AVAILABLE;
    }

    public String getSlotNumber() {
        return slotNumber;
    }

    public String getSlotType() {
        return slotType;
    }

    public Status getStatus() {
        return status;
    }

    public boolean isAvailable() {
        return status == Status.AVAILABLE;
    }

    public void updateStatus(Status newStatus) {
        this.status = newStatus;
    }

    public boolean accepts(Vehicle vehicle) {
        return slotType.equals(vehicle.getVehicleType());
    }

    public String displaySlot() {
        return slotNumber + " [" + slotType + "] - " + status.getLabel();
    }

    @Override
    public String toString() {
        return slotNumber + " (" + slotType + ")";
    }
}

class Reservation {

    public enum Status {
        RESERVED("Reserved"), CHECKED_IN("Checked In"),
        COMPLETED("Completed"), CANCELLED("Cancelled");

        private final String label;

        Status(String label) {
            this.label = label;
        }

        public String getLabel() {
            return label;
        }
    }

    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private final String reservationId;
    private final User user;
    private final Vehicle vehicle;
    private final ParkingSlot slot;
    private final LocalDateTime reservationDate;
    private Status status;
    private LocalDateTime checkInTime;
    private LocalDateTime checkOutTime;

    public Reservation(String reservationId, User user, Vehicle vehicle, ParkingSlot slot) {
        this.reservationId = reservationId;
        this.user = user;
        this.vehicle = vehicle;
        this.slot = slot;
        this.reservationDate = LocalDateTime.now();
        this.status = Status.RESERVED;
        slot.updateStatus(ParkingSlot.Status.RESERVED);
    }

    public String getReservationId() {
        return reservationId;
    }

    public User getUser() {
        return user;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public ParkingSlot getSlot() {
        return slot;
    }

    public LocalDateTime getReservationDate() {
        return reservationDate;
    }

    public Status getStatus() {
        return status;
    }

    public LocalDateTime getCheckInTime() {
        return checkInTime;
    }

    public LocalDateTime getCheckOutTime() {
        return checkOutTime;
    }

    public boolean isActive() {
        return status == Status.RESERVED || status == Status.CHECKED_IN;
    }

    public void cancelReservation() throws ParkingException {
        if (status != Status.RESERVED) {
            throw new ParkingException("Only a reservation that has not yet checked in can be cancelled. "
                    + reservationId + " is currently: " + status.getLabel() + ".");
        }
        status = Status.CANCELLED;
        slot.updateStatus(ParkingSlot.Status.AVAILABLE);
    }

    public void markCheckedIn() throws ParkingException {
        if (status != Status.RESERVED) {
            throw new ParkingException("Cannot check in " + reservationId
                    + " because its status is " + status.getLabel() + ".");
        }
        status = Status.CHECKED_IN;
        checkInTime = LocalDateTime.now();
        slot.updateStatus(ParkingSlot.Status.OCCUPIED);
    }

    public void markCheckedOut() throws ParkingException {
        if (status != Status.CHECKED_IN) {
            throw new ParkingException("Cannot check out " + reservationId
                    + " because the vehicle is not checked in (status: " + status.getLabel() + ").");
        }
        status = Status.COMPLETED;
        checkOutTime = LocalDateTime.now();
        slot.updateStatus(ParkingSlot.Status.AVAILABLE);
    }

    public static String formatTime(LocalDateTime time) {
        return time == null ? "-" : time.format(FORMAT);
    }

    public String displayReservation() {
        return reservationId + " | " + vehicle.getPlateNumber() + " | " + user.getName()
                + " | Slot " + slot.getSlotNumber() + " | " + status.getLabel()
                + " | Reserved: " + formatTime(reservationDate);
    }
}

class ParkingManager {

    public static final int MAX_SLOTS = 40;

    private final ParkingSlot[] parkingSlots = new ParkingSlot[MAX_SLOTS];
    private int slotCount = 0;

    private final List<User> users = new ArrayList<>();
    private final List<Vehicle> vehicles = new ArrayList<>();
    private final List<Reservation> reservations = new ArrayList<>();

    private int nextUserNo = 1;
    private int nextReservationNo = 1;

    public ParkingManager() {
        loadSampleSlots();
    }

    private void loadSampleSlots() {
        try {
            for (int i = 1; i <= 8; i++) {
                addSlot("A" + i, "Car");
            }
            for (int i = 1; i <= 4; i++) {
                addSlot("M" + i, "Motorcycle");
            }
        } catch (ParkingException e) {
            throw new IllegalStateException(e);
        }
    }

    public void addSlot(String slotNumber, String slotType) throws ParkingException {
        if (slotNumber == null || slotNumber.trim().isEmpty()) {
            throw new ParkingException("Please enter a slot number.");
        }
        slotNumber = slotNumber.trim().toUpperCase();
        if (!slotType.equals("Car") && !slotType.equals("Motorcycle")) {
            throw new ParkingException("Slot type must be Car or Motorcycle.");
        }
        if (findSlot(slotNumber) != null) {
            throw new ParkingException("Slot " + slotNumber + " already exists.");
        }
        if (slotCount >= MAX_SLOTS) {
            throw new ParkingException("The parking area is full (maximum of " + MAX_SLOTS + " slots).");
        }
        parkingSlots[slotCount++] = new ParkingSlot(slotNumber, slotType);
    }

    public void removeSlot(String slotNumber) throws ParkingException {
        for (int i = 0; i < slotCount; i++) {
            if (parkingSlots[i].getSlotNumber().equalsIgnoreCase(slotNumber)) {
                if (!parkingSlots[i].isAvailable()) {
                    throw new ParkingException("Slot " + slotNumber + " is "
                            + parkingSlots[i].getStatus().getLabel()
                            + ". Only available slots can be removed.");
                }
                for (int j = i; j < slotCount - 1; j++) {      // shift the array left
                    parkingSlots[j] = parkingSlots[j + 1];
                }
                parkingSlots[--slotCount] = null;
                return;
            }
        }
        throw new ParkingException("Slot " + slotNumber + " was not found.");
    }

    public ParkingSlot[] getSlots() {
        return Arrays.copyOf(parkingSlots, slotCount);
    }

    public ParkingSlot findSlot(String slotNumber) {
        for (int i = 0; i < slotCount; i++) {
            if (parkingSlots[i].getSlotNumber().equalsIgnoreCase(slotNumber)) {
                return parkingSlots[i];
            }
        }
        return null;
    }

    public List<ParkingSlot> getAvailableSlotsFor(Vehicle vehicle) {
        List<ParkingSlot> result = new ArrayList<>();
        for (int i = 0; i < slotCount; i++) {
            if (parkingSlots[i].isAvailable() && parkingSlots[i].accepts(vehicle)) {
                result.add(parkingSlots[i]);
            }
        }
        return result;
    }

    // ---------------------------------------------------- users and vehicles
    public Vehicle registerVehicle(String name, String contact,
            String vehicleType, String plate, String makeBrand)
            throws ParkingException {
        name = name.trim();
        contact = contact.trim();
        plate = plate.trim().toUpperCase();
        makeBrand = makeBrand.trim();

        if (name.isEmpty()) {
            throw new ParkingException("Please enter the user's full name.");
        }
        if (contact.isEmpty()) {
            throw new ParkingException("Please enter contact details.");
        }
        if (plate.isEmpty()) {
            throw new ParkingException("Please enter the plate number.");
        }
        if (makeBrand.isEmpty()) {
            throw new ParkingException("Please enter the vehicle make/brand.");
        }
        if (findVehicle(plate) != null) {
            throw new ParkingException("Plate number " + plate + " is already registered.");
        }

        User owner = findUserByNameAndContact(name, contact);
        if (owner == null) {
            String userId = String.format("U%03d", nextUserNo++);
            owner = new GeneralUser(userId, name, contact);
            users.add(owner);
        } else {
            owner.updateDetails(name, contact);
        }

        Vehicle vehicle = vehicleType.equals("Car")
                ? new Car(plate, owner, makeBrand)
                : new Motorcycle(plate, owner, makeBrand);
        vehicles.add(vehicle);
        return vehicle;
    }

    private User findUserByNameAndContact(String name, String contact) {
        for (User u : users) {
            if (u.getName().equalsIgnoreCase(name)
                    && u.getContactDetails().equalsIgnoreCase(contact)) {
                return u;
            }
        }
        return null;
    }

    public Vehicle findVehicle(String plate) {
        for (Vehicle v : vehicles) {
            if (v.getPlateNumber().equalsIgnoreCase(plate)) {
                return v;
            }
        }
        return null;
    }

    public List<Vehicle> getVehicles() {
        return new ArrayList<>(vehicles);
    }

    public Reservation reserveSlot(Vehicle vehicle, String slotNumber) throws ParkingException {
        if (vehicle == null) {
            throw new ParkingException("Please select a registered vehicle first.");
        }
        ParkingSlot slot = findSlot(slotNumber);
        if (slot == null) {
            throw new ParkingException("Please select a valid parking slot.");
        }

        if (findActiveReservationForVehicle(vehicle) != null) {
            throw new ParkingException("Vehicle " + vehicle.getPlateNumber()
                    + " already has an active reservation.");
        }
        if (!slot.accepts(vehicle)) {
            throw new ParkingException("Slot " + slot.getSlotNumber() + " is for "
                    + slot.getSlotType() + "s only. Please choose a " + vehicle.getVehicleType() + " slot.");
        }
        if (!slot.isAvailable()) {
            throw new ParkingException("Slot " + slot.getSlotNumber() + " is already "
                    + slot.getStatus().getLabel() + ". Please choose another slot.");
        }

        String id = String.format("RSV-%04d", nextReservationNo++);
        Reservation reservation = new Reservation(id, vehicle.getOwner(), vehicle, slot);
        reservations.add(reservation);
        return reservation;
    }

    public void cancelReservation(String reservationId) throws ParkingException {
        getReservationOrThrow(reservationId).cancelReservation();
    }

    public void checkIn(String reservationId) throws ParkingException {
        getReservationOrThrow(reservationId).markCheckedIn();
    }

    public void checkOut(String reservationId) throws ParkingException {
        getReservationOrThrow(reservationId).markCheckedOut();
    }

    private Reservation getReservationOrThrow(String reservationId) throws ParkingException {
        Reservation r = findReservation(reservationId);
        if (r == null) {
            throw new ParkingException("Reservation " + reservationId + " was not found.");
        }
        return r;
    }

    public Reservation findReservation(String reservationId) {
        for (Reservation r : reservations) {
            if (r.getReservationId().equalsIgnoreCase(reservationId)) {
                return r;
            }
        }
        return null;
    }

    public Reservation findActiveReservationForVehicle(Vehicle vehicle) {
        for (Reservation r : reservations) {
            if (r.isActive() && r.getVehicle() == vehicle) {
                return r;
            }
        }
        return null;
    }

    public Reservation findActiveReservationForSlot(ParkingSlot slot) {
        for (Reservation r : reservations) {
            if (r.isActive() && r.getSlot() == slot) {
                return r;
            }
        }
        return null;
    }

    public List<Reservation> searchReservation(String keyword) {
        String key = keyword.trim().toLowerCase();
        List<Reservation> result = new ArrayList<>();
        for (Reservation r : reservations) {
            if (r.getReservationId().toLowerCase().contains(key)
                    || r.getVehicle().getPlateNumber().toLowerCase().contains(key)
                    || r.getUser().getName().toLowerCase().contains(key)) {
                result.add(r);
            }
        }
        return result;
    }

    public List<Reservation> getReservations() {
        return new ArrayList<>(reservations);
    }

    public List<Reservation> getActiveReservations() {
        List<Reservation> result = new ArrayList<>();
        for (Reservation r : reservations) {
            if (r.isActive()) {
                result.add(r);
            }
        }
        return result;
    }

    public List<Reservation> getReservationsForVehicle(Vehicle vehicle) {
        List<Reservation> result = new ArrayList<>();
        if (vehicle == null) {
            return result;
        }
        for (int i = reservations.size() - 1; i >= 0; i--) {
            Reservation r = reservations.get(i);
            if (r.getVehicle().getPlateNumber().equalsIgnoreCase(vehicle.getPlateNumber())) {
                result.add(r);
            }
        }
        return result;
    }

    public int countSlots(ParkingSlot.Status status) {
        int count = 0;
        for (int i = 0; i < slotCount; i++) {
            if (parkingSlots[i].getStatus() == status) {
                count++;
            }
        }
        return count;
    }

    public int countReservations(Reservation.Status status) {
        int count = 0;
        for (Reservation r : reservations) {
            if (r.getStatus() == status) {
                count++;
            }
        }
        return count;
    }

    private static String line(String label, Object value) {
        StringBuilder sb = new StringBuilder("  " + label + " ");
        while (sb.length() < 26) {
            sb.append('.');
        }
        return sb.append(' ').append(value).append('\n').toString();
    }

    public String displaySummary() {
        StringBuilder sb = new StringBuilder();
        sb.append("PARKNEXT - PARKING SUMMARY\n");
        sb.append("==========================================\n\n");

        int carSlots = 0, motorSlots = 0;
        for (int i = 0; i < slotCount; i++) {
            if (parkingSlots[i].getSlotType().equals("Car")) {
                carSlots++;
            } else {
                motorSlots++;
            }
        }

        sb.append("PARKING SLOTS\n");
        sb.append(line("Total slots", slotCount + " (capacity " + MAX_SLOTS + ")"));
        for (ParkingSlot.Status s : ParkingSlot.Status.values()) {
            sb.append(line(s.getLabel(), countSlots(s)));
        }
        sb.append(line("Car slots", carSlots));
        sb.append(line("Motorcycle slots", motorSlots));

        sb.append("\nRESERVATIONS\n");
        sb.append(line("All transactions", reservations.size()));
        for (Reservation.Status s : Reservation.Status.values()) {
            sb.append(line(s.getLabel(), countReservations(s)));
        }

        sb.append("\nREGISTERED\n");
        sb.append(line("Users", users.size()));
        sb.append(line("Vehicles", vehicles.size()));

        sb.append("\nVEHICLES CURRENTLY PARKED\n");
        boolean any = false;
        for (Reservation r : reservations) {
            if (r.getStatus() == Reservation.Status.CHECKED_IN) {
                sb.append("  ").append(r.getSlot().getSlotNumber()).append("  -  ")
                        .append(r.getVehicle().getPlateNumber()).append("  (")
                        .append(r.getUser().getName()).append(")  since ")
                        .append(Reservation.formatTime(r.getCheckInTime())).append('\n');
                any = true;
            }
        }
        if (!any) {
            sb.append("  None\n");
        }
        return sb.toString();
    }
}

class ParkNextGUI extends JPanel {

    private static final long serialVersionUID = 1L;

    private static final Color NAVY = new Color(26, 31, 54);
    private static final Color GREEN = new Color(34, 197, 94);
    private static final Color ORANGE = new Color(245, 158, 11);
    private static final Color RED = new Color(239, 68, 68);
    private static final Color BACKGROUND = new Color(244, 247, 251);
    private static final Color SURFACE = Color.WHITE;
    private static final Color TEXT = new Color(31, 41, 55);
    private static final Color MUTED = new Color(100, 116, 139);

    private final transient ParkingManager manager;
    private boolean driverMode = true;
    private boolean updating = false;      // stops combo-box events while lists are rebuilt

    private final JTabbedPane tabs;
    private final JLabel statusBar;
    private JComboBox<String> modeSelector;

    // Parking Slots tab
    private JPanel slotGrid;
    private JLabel countLabel;

    private JComboBox<String> vehicleTypeBox;
    private JTextField nameField, contactField, plateField, makeBrandField;

    private JComboBox<Vehicle> vehicleBox;
    private JComboBox<ParkingSlot> slotBox;
    private DefaultTableModel myReservationModel;
    private JTable myReservationTable;

    private DefaultTableModel activeModel;
    private JTable activeTable;

    private JTextField searchField;
    private DefaultTableModel recordsModel;

    private JTextArea summaryArea;

    private JTextField newSlotField;
    private JComboBox<String> newSlotTypeBox;
    private DefaultTableModel manageModel;
    private JTable manageTable;

    public ParkNextGUI(ParkingManager manager) {
        this.manager = manager;
        setLayout(new BorderLayout());
        setBackground(BACKGROUND);

        add(buildHeader(), BorderLayout.NORTH);

        tabs = new JTabbedPane();
        tabs.setFont(tabs.getFont().deriveFont(Font.BOLD, 14f));
        tabs.setBackground(SURFACE);
        tabs.setForeground(TEXT);
        populateTabs();
        add(tabs, BorderLayout.CENTER);

        statusBar = new JLabel(" Welcome to PARKNEXT.");
        statusBar.setOpaque(true);
        statusBar.setBackground(SURFACE);
        statusBar.setForeground(MUTED);
        statusBar.setFont(statusBar.getFont().deriveFont(Font.PLAIN, 13f));
        statusBar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(226, 232, 240)),
                new EmptyBorder(8, 14, 8, 14)));
        add(statusBar, BorderLayout.SOUTH);

        SwingUtilities.invokeLater(() -> {
            applyModernTheme(this);
            refreshAll();
        });
    }

    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(NAVY);
        header.setBorder(new EmptyBorder(12, 18, 12, 18));

        JLabel title = new JLabel("PARKNEXT");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 30f));
        title.setForeground(Color.WHITE);

        JLabel subtitle = new JLabel("Intelligent Parking Slot Reservation System");
        subtitle.setForeground(new Color(196, 208, 230));
        subtitle.setFont(subtitle.getFont().deriveFont(Font.PLAIN, 14f));

        JPanel left = new JPanel(new GridLayout(2, 1));
        left.setOpaque(false);
        left.add(title);
        left.add(subtitle);

        JLabel roleLabel = new JLabel("Mode:");
        roleLabel.setForeground(Color.WHITE);
        roleLabel.setFont(roleLabel.getFont().deriveFont(Font.BOLD, 13f));

        modeSelector = new JComboBox<>(new String[]{"Administrator", "User / Driver"});
        modeSelector.setSelectedIndex(driverMode ? 1 : 0);
        modeSelector.addActionListener(e -> changeMode());

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 12, 10));
        right.setOpaque(false);
        right.add(roleLabel);
        right.add(modeSelector);

        header.add(left, BorderLayout.WEST);
        header.add(right, BorderLayout.EAST);
        return header;
    }

    private void changeMode() {
        boolean selectedDriverMode = modeSelector.getSelectedIndex() == 1;
        if (selectedDriverMode == driverMode) {
            return;
        }
        if (!selectedDriverMode && !PARKNEXT.authenticateAdmin()) {
            modeSelector.setSelectedIndex(driverMode ? 1 : 0);
            return;
        }

        driverMode = selectedDriverMode;
        populateTabs();
        refreshAll();
        resizeForMode();
    }

    private void resizeForMode() {
        Window window = SwingUtilities.getWindowAncestor(this);
        if (window instanceof JFrame frame) {
            frame.setMinimumSize(new Dimension(980, 680));
            frame.setSize(new Dimension(1180, 760));
            frame.setLocationRelativeTo(null);
        }
    }

    private void populateTabs() {
        tabs.removeAll();
        if (driverMode) {
            tabs.addTab("Register", buildRegisterTab());
        } else {
            tabs.addTab("Parking Slots", buildSlotsTab());
            tabs.addTab("Reserve a Slot", buildReserveTab());
            tabs.addTab("Check-In / Out", buildCheckInTab());
            tabs.addTab("Records", buildRecordsTab());
            tabs.addTab("Summary", buildSummaryTab());
            tabs.addTab("Manage Slots", buildManageTab());
        }
    }

    private JPanel buildSlotsTab() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(12, 12, 12, 12));

        JPanel legend = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        legend.add(new JLabel("Legend:"));
        legend.add(legendChip("Available", GREEN));
        legend.add(legendChip("Reserved", ORANGE));
        legend.add(legendChip("Occupied", RED));
        legend.add(new JLabel("   (click a slot for details)"));
        panel.add(legend, BorderLayout.NORTH);

        slotGrid = new JPanel(new GridLayout(0, 4, 14, 14));
        slotGrid.setBackground(BACKGROUND);
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.add(slotGrid, BorderLayout.NORTH);
        panel.add(new JScrollPane(wrapper), BorderLayout.CENTER);

        countLabel = new JLabel();
        countLabel.setFont(countLabel.getFont().deriveFont(Font.BOLD, 13f));
        panel.add(countLabel, BorderLayout.SOUTH);
        return panel;
    }

    private JLabel legendChip(String text, Color color) {
        JLabel chip = new JLabel(text, SwingConstants.CENTER);
        chip.setOpaque(true);
        chip.setBackground(color);
        chip.setForeground(Color.WHITE);
        chip.setBorder(new EmptyBorder(3, 12, 3, 12));
        return chip;
    }

    private void refreshSlots() {
        slotGrid.removeAll();
        for (ParkingSlot slot : manager.getSlots()) {
            slotGrid.add(createSlotCard(slot));
        }
        countLabel.setText("Available: " + manager.countSlots(ParkingSlot.Status.AVAILABLE)
                + "     Reserved: " + manager.countSlots(ParkingSlot.Status.RESERVED)
                + "     Occupied: " + manager.countSlots(ParkingSlot.Status.OCCUPIED));
        slotGrid.revalidate();
        slotGrid.repaint();
    }

    private JLabel createSlotCard(ParkingSlot slot) {
        Color color = statusColor(slot.getStatus());
        JLabel card = new JLabel("<html><div style='text-align:center'><span style='font-size:18px'><b>"
                + slot.getSlotNumber() + "</b></span><br>" + slot.getSlotType() + "<br><b>"
                + slot.getStatus().getLabel() + "</b></div></html>", SwingConstants.CENTER);
        card.setOpaque(true);
        card.setBackground(color);
        card.setForeground(Color.WHITE);
        card.setBorder(new LineBorder(color.darker(), 2, true));
        card.setPreferredSize(new Dimension(150, 100));
        card.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        card.setToolTipText("Click for details");
        card.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                showSlotDetails(slot);
            }
        });
        return card;
    }

    private Color statusColor(ParkingSlot.Status status) {
        return switch (status) {
            case AVAILABLE ->
                GREEN;
            case RESERVED ->
                ORANGE;
            default ->
                RED;
        };
    }

    private void showSlotDetails(ParkingSlot slot) {
        StringBuilder sb = new StringBuilder();
        sb.append("Slot:   ").append(slot.getSlotNumber()).append('\n');
        sb.append("Type:   ").append(slot.getSlotType()).append('\n');
        sb.append("Status: ").append(slot.getStatus().getLabel()).append('\n');
        Reservation r = manager.findActiveReservationForSlot(slot);
        if (r != null) {
            sb.append("\nReservation: ").append(r.getReservationId()).append('\n');
            sb.append("Vehicle:     ").append(r.getVehicle().getPlateNumber()).append(" (")
                    .append(r.getVehicle().getMakeBrand()).append(")\n");
            sb.append("Owner:       ").append(r.getUser().getName()).append('\n');
            sb.append("Reserved at: ").append(Reservation.formatTime(r.getReservationDate())).append('\n');
            if (r.getCheckInTime() != null) {
                sb.append("Checked in:  ").append(Reservation.formatTime(r.getCheckInTime())).append('\n');
            }
        }
        JOptionPane.showMessageDialog(this, sb.toString(), "Slot " + slot.getSlotNumber(),
                JOptionPane.INFORMATION_MESSAGE);
    }

    private JPanel buildRegisterTab() {
        JPanel panel = new JPanel(new BorderLayout(12, 12));
        panel.setBorder(new EmptyBorder(12, 12, 12, 12));

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Driver Registration"));

        nameField = new JTextField(24);
        contactField = new JTextField(24);
        vehicleTypeBox = new JComboBox<>(new String[]{"Car", "Motorcycle"});
        plateField = new JTextField(24);
        makeBrandField = new JTextField(24);

        int row = 0;
        addRow(form, row++, new JLabel("Full Name:"), nameField);
        addRow(form, row++, new JLabel("Contact Details:"), contactField);
        addRow(form, row++, new JLabel("Vehicle Type:"), vehicleTypeBox);
        addRow(form, row++, new JLabel("Plate Number:"), plateField);
        addRow(form, row++, new JLabel("Make/Brand:"), makeBrandField);

        JButton registerButton = new JButton("Register");
        registerButton.addActionListener(e -> registerVehicle());
        GridBagConstraints gc = new GridBagConstraints();
        gc.gridx = 0;
        gc.gridy = row;
        gc.gridwidth = 2;
        gc.insets = new Insets(14, 6, 6, 6);
        gc.fill = GridBagConstraints.HORIZONTAL;
        form.add(registerButton, gc);

        panel.add(form, BorderLayout.NORTH);
        return panel;
    }

    private void addRow(JPanel form, int row, JComponent label, JComponent field) {
        GridBagConstraints gc = new GridBagConstraints();
        gc.insets = new Insets(5, 6, 5, 6);
        gc.anchor = GridBagConstraints.WEST;
        gc.gridx = 0;
        gc.gridy = row;
        form.add(label, gc);
        gc.gridx = 1;
        gc.fill = GridBagConstraints.HORIZONTAL;
        gc.weightx = 1;
        form.add(field, gc);
    }

    private void registerVehicle() {
        try {
            Vehicle v = manager.registerVehicle(
                    nameField.getText(), contactField.getText(),
                    (String) vehicleTypeBox.getSelectedItem(),
                    plateField.getText(), makeBrandField.getText());

            nameField.setText("");
            contactField.setText("");
            plateField.setText("");
            makeBrandField.setText("");
            refreshAll();
            setStatus("Registered " + v.getOwner().getName() + " with vehicle " + v.getPlateNumber() + ".");
            JOptionPane.showMessageDialog(this,
                    "Registration successful!\n\nUser ID: " + v.getOwner().getUserId()
                    + "\nPlate: " + v.getPlateNumber()
                    + "\nVehicle: " + v.displayVehicleType()
                    + "\nMake/Brand: " + v.getMakeBrand(),
                    "PARKNEXT", JOptionPane.INFORMATION_MESSAGE);
        } catch (ParkingException ex) {
            showError(ex.getMessage());
        }
    }

    private JPanel buildReserveTab() {
        JPanel panel = new JPanel(new BorderLayout(12, 12));
        panel.setBorder(new EmptyBorder(12, 12, 12, 12));

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("New Reservation"));

        vehicleBox = new JComboBox<>();
        slotBox = new JComboBox<>();
        vehicleBox.addActionListener(e -> {
            if (updating) {
                return;
            }
            refreshSlotBox();
            refreshMyReservations();
        });

        JButton reserveButton = new JButton("Reserve Slot");
        reserveButton.addActionListener(e -> reserveSlot());

        addRow(form, 0, new JLabel("Registered Vehicle:"), vehicleBox);
        addRow(form, 1, new JLabel("Available Slot:"), slotBox);
        GridBagConstraints gc = new GridBagConstraints();
        gc.gridx = 1;
        gc.gridy = 2;
        gc.insets = new Insets(10, 6, 6, 6);
        gc.anchor = GridBagConstraints.EAST;
        form.add(reserveButton, gc);
        panel.add(form, BorderLayout.NORTH);

        myReservationModel = makeModel("Reservation ID", "Plate", "Owner", "Slot",
                "Reserved At", "Status", "Checked In", "Checked Out");
        myReservationTable = new JTable(myReservationModel);
        myReservationTable.setRowHeight(24);
        setColumnWidths(myReservationTable, 110, 90, 150, 60, 130, 90, 130, 130);

        JButton cancelButton = new JButton("Cancel Selected Reservation");
        cancelButton.addActionListener(e -> cancelFrom(myReservationTable, myReservationModel));

        JPanel bottom = new JPanel(new BorderLayout(6, 6));
        bottom.setBorder(BorderFactory.createTitledBorder("Reservations for the Selected Vehicle"));
        bottom.add(new JScrollPane(myReservationTable), BorderLayout.CENTER);
        JPanel buttonRow = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        buttonRow.add(cancelButton);
        bottom.add(buttonRow, BorderLayout.SOUTH);
        panel.add(bottom, BorderLayout.CENTER);
        return panel;
    }

    private void refreshVehicleBox() {
        updating = true;
        Object previous = vehicleBox.getSelectedItem();
        vehicleBox.removeAllItems();
        for (Vehicle v : manager.getVehicles()) {
            vehicleBox.addItem(v);
        }
        if (previous != null) {
            vehicleBox.setSelectedItem(previous);
        }
        updating = false;
    }

    private void refreshSlotBox() {
        updating = true;
        slotBox.removeAllItems();
        Vehicle v = (Vehicle) vehicleBox.getSelectedItem();
        if (v != null) {
            for (ParkingSlot s : manager.getAvailableSlotsFor(v)) {
                slotBox.addItem(s);
            }
        }
        updating = false;
    }

    private void refreshMyReservations() {
        myReservationModel.setRowCount(0);
        Vehicle v = (Vehicle) vehicleBox.getSelectedItem();
        if (v == null) {
            return;
        }
        for (Reservation r : manager.getReservationsForVehicle(v)) {
            myReservationModel.addRow(reservationRow(r));
        }
    }

    private void reserveSlot() {
        try {
            Vehicle v = (Vehicle) vehicleBox.getSelectedItem();
            ParkingSlot s = (ParkingSlot) slotBox.getSelectedItem();
            if (s == null) {
                throw new ParkingException("No available slot to reserve for this vehicle.");
            }
            Reservation r = manager.reserveSlot(v, s.getSlotNumber());
            refreshAll();
            vehicleBox.setSelectedItem(v);
            refreshMyReservations();
            setStatus("Reserved slot " + s.getSlotNumber() + " for " + v.getPlateNumber() + ".");
            JOptionPane.showMessageDialog(this,
                    "Reservation confirmed!\n\nReservation ID: " + r.getReservationId()
                    + "\nSlot: " + s.getSlotNumber()
                    + "\nVehicle: " + v.getPlateNumber()
                    + "\nReserved at: " + Reservation.formatTime(r.getReservationDate()),
                    "PARKNEXT", JOptionPane.INFORMATION_MESSAGE);
        } catch (ParkingException ex) {
            refreshAll();       // the slot list may be out of date, so reload it
            showError(ex.getMessage());
        }
    }

    private JPanel buildCheckInTab() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(12, 12, 12, 12));

        activeModel = makeModel("Reservation ID", "Plate", "Owner", "Slot",
                "Reserved At", "Status", "Checked In", "Checked Out");
        activeTable = new JTable(activeModel);
        activeTable.setRowHeight(24);
        setColumnWidths(activeTable, 110, 90, 150, 60, 130, 90, 130, 130);

        JPanel center = new JPanel(new BorderLayout());
        center.setBorder(BorderFactory.createTitledBorder("Active Reservations (select one)"));
        center.add(new JScrollPane(activeTable), BorderLayout.CENTER);
        panel.add(center, BorderLayout.CENTER);

        JButton checkInButton = new JButton("Confirm Check-In");
        JButton checkOutButton = new JButton("Record Check-Out");
        JButton cancelButton = new JButton("Cancel Reservation");
        checkInButton.addActionListener(e -> checkInOrOut(true));
        checkOutButton.addActionListener(e -> checkInOrOut(false));
        cancelButton.addActionListener(e -> cancelFrom(activeTable, activeModel));

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 14, 6));
        buttons.add(checkInButton);
        buttons.add(checkOutButton);
        buttons.add(cancelButton);
        panel.add(buttons, BorderLayout.SOUTH);
        return panel;
    }

    private void checkInOrOut(boolean checkIn) {
        String id = selectedId(activeTable, activeModel);
        if (id == null) {
            showError("Please select a reservation from the table first.");
            return;
        }
        try {
            if (checkIn) {
                manager.checkIn(id);
            } else {
                manager.checkOut(id);
            }
            refreshAll();
            setStatus((checkIn ? "Checked in " : "Checked out ") + id + ".");
        } catch (ParkingException ex) {
            showError(ex.getMessage());
        }
    }

    private void refreshActiveTable() {
        activeModel.setRowCount(0);
        for (Reservation r : manager.getActiveReservations()) {
            activeModel.addRow(reservationRow(r));
        }
    }

    private JPanel buildRecordsTab() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(12, 12, 12, 12));

        searchField = new JTextField(22);
        JButton searchButton = new JButton("Search");
        JButton showAllButton = new JButton("Show All");
        searchButton.addActionListener(e -> refreshRecords(searchField.getText()));
        searchField.addActionListener(e -> refreshRecords(searchField.getText()));
        showAllButton.addActionListener(e -> {
            searchField.setText("");
            refreshRecords("");
        });

        JPanel bar = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        bar.add(new JLabel("Plate number / Reservation ID / Owner:"));
        bar.add(searchField);
        bar.add(searchButton);
        bar.add(showAllButton);
        panel.add(bar, BorderLayout.NORTH);

        recordsModel = makeModel("Reservation ID", "Plate", "Owner", "Slot",
                "Reserved At", "Status", "Checked In", "Checked Out");
        JTable table = new JTable(recordsModel);
        table.setRowHeight(24);
        table.setAutoCreateRowSorter(true);
        setColumnWidths(table, 110, 90, 150, 60, 130, 90, 130, 130);
        JPanel center = new JPanel(new BorderLayout());
        center.setBorder(BorderFactory.createTitledBorder("Parking History"));
        center.add(new JScrollPane(table), BorderLayout.CENTER);
        panel.add(center, BorderLayout.CENTER);
        return panel;
    }

    private void refreshRecords(String keyword) {
        recordsModel.setRowCount(0);
        List<Reservation> list = (keyword == null || keyword.trim().isEmpty())
                ? manager.getReservations() : manager.searchReservation(keyword);
        for (Reservation r : list) {
            recordsModel.addRow(reservationRow(r));
        }
        if (keyword != null && !keyword.trim().isEmpty()) {
            setStatus(list.size() + " record(s) found for \"" + keyword.trim() + "\".");
        }
    }

    private JPanel buildSummaryTab() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(12, 12, 12, 12));
        summaryArea = new JTextArea();
        summaryArea.setEditable(false);
        summaryArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 14));
        summaryArea.setMargin(new Insets(10, 12, 10, 12));
        panel.add(new JScrollPane(summaryArea), BorderLayout.CENTER);

        JButton refresh = new JButton("Refresh Summary");
        refresh.addActionListener(e -> refreshSummary());
        JPanel south = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        south.add(refresh);
        panel.add(south, BorderLayout.SOUTH);
        return panel;
    }

    private void refreshSummary() {
        summaryArea.setText(manager.displaySummary());
        summaryArea.setCaretPosition(0);
    }

    private JPanel buildManageTab() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(new EmptyBorder(12, 12, 12, 12));

        newSlotField = new JTextField(8);
        newSlotTypeBox = new JComboBox<>(new String[]{"Car", "Motorcycle"});
        JButton addButton = new JButton("Add Slot");
        addButton.addActionListener(e -> addSlot());
        newSlotField.addActionListener(e -> addSlot());

        JPanel bar = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        bar.setBorder(BorderFactory.createTitledBorder("Add a Parking Slot"));
        bar.add(new JLabel("Slot Number:"));
        bar.add(newSlotField);
        bar.add(new JLabel("Type:"));
        bar.add(newSlotTypeBox);
        bar.add(addButton);
        panel.add(bar, BorderLayout.NORTH);

        manageModel = makeModel("Slot", "Type", "Status");
        manageTable = new JTable(manageModel);
        manageTable.setRowHeight(24);
        JPanel center = new JPanel(new BorderLayout());
        center.setBorder(BorderFactory.createTitledBorder("All Parking Slots"));
        center.add(new JScrollPane(manageTable), BorderLayout.CENTER);
        panel.add(center, BorderLayout.CENTER);

        JButton removeButton = new JButton("Remove Selected Slot");
        removeButton.addActionListener(e -> removeSlot());
        JPanel south = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        south.add(removeButton);
        panel.add(south, BorderLayout.SOUTH);
        return panel;
    }

    private void addSlot() {
        try {
            manager.addSlot(newSlotField.getText(), (String) newSlotTypeBox.getSelectedItem());
            setStatus("Slot " + newSlotField.getText().trim().toUpperCase() + " added.");
            newSlotField.setText("");
            refreshAll();
        } catch (ParkingException ex) {
            showError(ex.getMessage());
        }
    }

    private void removeSlot() {
        int row = manageTable.getSelectedRow();
        if (row < 0) {
            showError("Please select a slot from the table first.");
            return;
        }
        String number = (String) manageModel.getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "Remove slot " + number + "?",
                "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            manager.removeSlot(number);
            setStatus("Slot " + number + " removed.");
            refreshAll();
        } catch (ParkingException ex) {
            showError(ex.getMessage());
        }
    }

    private void refreshManageTable() {
        manageModel.setRowCount(0);
        for (ParkingSlot s : manager.getSlots()) {
            manageModel.addRow(new Object[]{s.getSlotNumber(), s.getSlotType(), s.getStatus().getLabel()});
        }
    }

    private void refreshAll() {
        if (driverMode) {
            return;
        }
        refreshSlots();
        refreshVehicleBox();
        refreshSlotBox();
        refreshMyReservations();
        refreshActiveTable();
        refreshRecords(searchField == null ? "" : searchField.getText());
        refreshSummary();
        refreshManageTable();
    }

    private void cancelFrom(JTable table, DefaultTableModel model) {
        String id = selectedId(table, model);
        if (id == null) {
            showError("Please select a reservation from the table first.");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "Cancel reservation " + id + "?",
                "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            manager.cancelReservation(id);
            refreshAll();
            setStatus("Reservation " + id + " cancelled.");
        } catch (ParkingException ex) {
            showError(ex.getMessage());
        }
    }

    private String selectedId(JTable table, DefaultTableModel model) {
        int viewRow = table.getSelectedRow();
        if (viewRow < 0) {
            return null;
        }
        return (String) model.getValueAt(table.convertRowIndexToModel(viewRow), 0);
    }

    private Object[] reservationRow(Reservation r) {
        return new Object[]{r.getReservationId(), r.getVehicle().getPlateNumber(), r.getUser().getName(),
            r.getSlot().getSlotNumber(), Reservation.formatTime(r.getReservationDate()),
            r.getStatus().getLabel(), Reservation.formatTime(r.getCheckInTime()),
            Reservation.formatTime(r.getCheckOutTime())};
    }

    private void setColumnWidths(JTable table, int... widths) {
        for (int i = 0; i < widths.length && i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);
        }
    }

    private DefaultTableModel makeModel(String... columns) {
        return new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    private void applyModernTheme(Container root) {
        for (Component component : root.getComponents()) {
            if (component instanceof JPanel panel) {
                if (!NAVY.equals(panel.getBackground()) && panel != slotGrid) {
                    panel.setBackground(BACKGROUND);
                }
                if (NAVY.equals(panel.getBackground()) || panel == slotGrid) {
                    continue;
                }
            } else if (component instanceof JButton button) {
                button.setFont(button.getFont().deriveFont(Font.BOLD, 13f));
                button.setBackground(new Color(235, 240, 248));
                button.setForeground(NAVY);
                button.setFocusPainted(false);
                button.setBorder(new EmptyBorder(8, 14, 8, 14));
                button.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            } else if (component instanceof JTextField field) {
                field.setFont(field.getFont().deriveFont(Font.PLAIN, 13f));
                field.setBorder(BorderFactory.createCompoundBorder(
                        new LineBorder(new Color(203, 213, 225), 1, true),
                        new EmptyBorder(7, 9, 7, 9)));
            } else if (component instanceof JComboBox<?> combo) {
                combo.setFont(combo.getFont().deriveFont(Font.PLAIN, 13f));
                combo.setBackground(SURFACE);
            } else if (component instanceof JTable table) {
                table.setRowHeight(28);
                table.setShowHorizontalLines(true);
                table.setShowVerticalLines(false);
                table.setGridColor(new Color(226, 232, 240));
                table.setSelectionBackground(new Color(219, 234, 254));
                table.setSelectionForeground(NAVY);
                table.setFont(table.getFont().deriveFont(Font.PLAIN, 13f));
                table.getTableHeader().setBackground(NAVY);
                table.getTableHeader().setForeground(Color.WHITE);
                table.getTableHeader().setFont(table.getTableHeader().getFont().deriveFont(Font.BOLD, 13f));
                table.getTableHeader().setPreferredSize(new Dimension(0, 34));
            } else if (component instanceof JTextArea area) {
                area.setBackground(SURFACE);
                area.setForeground(TEXT);
                area.setBorder(new EmptyBorder(14, 14, 14, 14));
            } else if (component instanceof JLabel label
                    && !label.getForeground().equals(Color.WHITE)
                    && label != statusBar) {
                label.setForeground(TEXT);
            }
            if (component instanceof Container container) {
                applyModernTheme(container);
            }
        }
    }

    private void setStatus(String message) {
        statusBar.setText(" " + message);
    }

    private void showError(String message) {
        setStatus("Error: " + message);
        JOptionPane.showMessageDialog(this, message, "PARKNEXT", JOptionPane.WARNING_MESSAGE);
    }
}

public class PARKNEXT {

    private static final String ADMIN_PASSWORD = "1234";

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            useNimbus();
            ParkingManager manager = new ParkingManager();

            JFrame window = new JFrame("PARKNEXT - Intelligent Parking Slot Reservation System");
            window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            window.setContentPane(new ParkNextGUI(manager));
            window.setSize(1180, 760);
            window.setMinimumSize(new Dimension(980, 680));
            window.setLocationRelativeTo(null);
            window.setVisible(true);
        });
    }

    static boolean authenticateAdmin() {
        for (int attempt = 0; attempt < 3; attempt++) {
            JPasswordField passwordField = new JPasswordField(12);
            int result = JOptionPane.showConfirmDialog(null, passwordField,
                    "Enter Administrator Password", JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.QUESTION_MESSAGE);
            if (result != JOptionPane.OK_OPTION) {
                return false;
            }

            char[] enteredPassword = passwordField.getPassword();
            char[] expectedPassword = ADMIN_PASSWORD.toCharArray();
            boolean authenticated = Arrays.equals(enteredPassword, expectedPassword);
            Arrays.fill(enteredPassword, '\0');
            Arrays.fill(expectedPassword, '\0');
            if (authenticated) {
                return true;
            }
            JOptionPane.showMessageDialog(null, "Incorrect password. Please try again.",
                    "PARKNEXT", JOptionPane.WARNING_MESSAGE);
        }
        return false;
    }

    public static void useNimbus() {
        try {
            for (UIManager.LookAndFeelInfo info : UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    UIManager.put("control", new Color(244, 247, 251));
                    UIManager.put("nimbusLightBackground", new Color(255, 255, 255));
                    UIManager.put("nimbusBase", new Color(26, 31, 54));
                    UIManager.put("nimbusFocus", new Color(59, 130, 246));
                    UIManager.put("textForeground", new Color(31, 41, 55));
                    UIManager.put("nimbusSelectionBackground", new Color(219, 234, 254));
                    UIManager.put("TableHeader.background", new Color(26, 31, 54));
                    UIManager.put("Table.alternateRowColor", new Color(248, 250, 252));
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException
                | UnsupportedLookAndFeelException ignored) {
        }
    }
}
