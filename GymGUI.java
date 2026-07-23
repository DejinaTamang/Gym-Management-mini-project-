
import java.awt.*;
import java.io.*;
import java.util.ArrayList;
import javax.swing.*;

// Main GUI class for the Gym Management System.
// Handles all user interactions, member management, and file operations.
public class GymGUI {

    // GUI components and member list
    private JFrame frame;
    private JTextField idField, nameField, locationField, phoneField, emailField, referralField, paidAmountField, removalReasonField, trainerField;
    private JTextField regularPlanPriceField, premiumPlanChargeField, discountAmountField;
    private JRadioButton maleButton, femaleButton;
    private JComboBox<String> planComboBox;
    private JComboBox<Integer> yearComboBox, dayComboBox;
    private JComboBox<String> monthComboBox;
    private JComboBox<Integer> startYearComboBox, startDayComboBox;
    private JComboBox<String> startMonthComboBox;
    private JButton addRegularButton, addPremiumButton, activateButton, deactivateButton, markAttendanceButton, upgradePlanButton, calculateDiscountButton, revertRegularButton, revertPremiumButton, payDueButton, displayButton, clearButton, saveButton, readButton;
    private ArrayList<GymMember> members;

    // Constructor initializes member list and GUI
    public GymGUI() {
        members = new ArrayList<>();
        initializeGUI();
    }

    /**
     * Set up all GUI components, layout, and event listeners.
     */
    private void initializeGUI() {
        frame = new JFrame("Gym Management System");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(900, 700);
        frame.setLayout(new GridLayout(0, 2));

        // Input fields for member details
        frame.add(new JLabel("ID:"));
        idField = new JTextField();
        frame.add(idField);

        frame.add(new JLabel("Name:"));
        nameField = new JTextField();
        frame.add(nameField);

        frame.add(new JLabel("Location:"));
        locationField = new JTextField();
        frame.add(locationField);

        frame.add(new JLabel("Phone:"));
        phoneField = new JTextField();
        frame.add(phoneField);

        frame.add(new JLabel("Email:"));
        emailField = new JTextField();
        frame.add(emailField);

        // Gender selection
        frame.add(new JLabel("Gender:"));
        maleButton = new JRadioButton("Male");
        femaleButton = new JRadioButton("Female");
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(maleButton);
        genderGroup.add(femaleButton);
        JPanel genderPanel = new JPanel();
        genderPanel.add(maleButton);
        genderPanel.add(femaleButton);
        frame.add(genderPanel);

        // Date of Birth selection
        frame.add(new JLabel("DOB:"));
        yearComboBox = new JComboBox<>();
        for (int y = 1990; y <= 2006; y++) {
            yearComboBox.addItem(y);
        }
        String[] months = {"January", "February", "March", "April", "May", "June",
            "July", "August", "September", "October", "November", "December"};
        monthComboBox = new JComboBox<>(months);
        dayComboBox = new JComboBox<>();
        for (int d = 1; d <= 31; d++) {
            dayComboBox.addItem(d);
        }
        JPanel dobPanel = new JPanel();
        dobPanel.add(yearComboBox);
        dobPanel.add(monthComboBox);
        dobPanel.add(dayComboBox);
        frame.add(dobPanel);

        // Membership start date selection
        frame.add(new JLabel("Membership Start Date:"));
        startYearComboBox = new JComboBox<>();
        for (int y = 2020; y <= 2026; y++) {
            startYearComboBox.addItem(y);
        }
        startMonthComboBox = new JComboBox<>(months);
        startDayComboBox = new JComboBox<>();
        for (int d = 1; d <= 31; d++) {
            startDayComboBox.addItem(d);
        }
        JPanel startDatePanel = new JPanel();
        startDatePanel.add(startYearComboBox);
        startDatePanel.add(startMonthComboBox);
        startDatePanel.add(startDayComboBox);
        frame.add(startDatePanel);

        // Other input fields
        frame.add(new JLabel("Referral Source:"));
        referralField = new JTextField();
        frame.add(referralField);

        frame.add(new JLabel("Paid Amount:"));
        paidAmountField = new JTextField();
        frame.add(paidAmountField);

        frame.add(new JLabel("Removal Reason:"));
        removalReasonField = new JTextField();
        frame.add(removalReasonField);

        frame.add(new JLabel("Trainer's Name:"));
        trainerField = new JTextField();
        frame.add(trainerField);

        // Plan price fields
        frame.add(new JLabel("Regular Plan Price:"));
        regularPlanPriceField = new JTextField("6500");
        regularPlanPriceField.setEditable(false);
        frame.add(regularPlanPriceField);

        frame.add(new JLabel("Premium Plan Charge:"));
        premiumPlanChargeField = new JTextField("50000");
        premiumPlanChargeField.setEditable(false);
        frame.add(premiumPlanChargeField);

        frame.add(new JLabel("Discount Amount:"));
        discountAmountField = new JTextField();
        discountAmountField.setEditable(false);
        frame.add(discountAmountField);

        // Plan selection for regular members
        frame.add(new JLabel("Plan (Regular Members Only):"));
        planComboBox = new JComboBox<>(new String[]{"Basic", "Standard", "Deluxe"});
        planComboBox.addActionListener(e -> {
            String selectedPlan = (String) planComboBox.getSelectedItem();
            double price;
            switch (selectedPlan.toLowerCase()) {
                case "basic":
                    price = 6500;
                    break;
                case "standard":
                    price = 12500;
                    break;
                case "deluxe":
                    price = 18500;
                    break;
                default:
                    price = 0;
            }
            regularPlanPriceField.setText(String.valueOf(price));
        });
        frame.add(planComboBox);

        // Action buttons
        addRegularButton = new JButton("Add Regular Member");
        frame.add(addRegularButton);

        addPremiumButton = new JButton("Add Premium Member");
        frame.add(addPremiumButton);

        activateButton = new JButton("Activate Membership");
        frame.add(activateButton);

        deactivateButton = new JButton("Deactivate Membership");
        frame.add(deactivateButton);

        markAttendanceButton = new JButton("Mark Attendance");
        frame.add(markAttendanceButton);

        upgradePlanButton = new JButton("Upgrade Plan");
        frame.add(upgradePlanButton);

        calculateDiscountButton = new JButton("Calculate Discount");
        frame.add(calculateDiscountButton);

        revertRegularButton = new JButton("Revert Regular Member");
        frame.add(revertRegularButton);

        revertPremiumButton = new JButton("Revert Premium Member");
        frame.add(revertPremiumButton);

        payDueButton = new JButton("Pay Due Amount");
        frame.add(payDueButton);

        displayButton = new JButton("Display Members");
        frame.add(displayButton);

        clearButton = new JButton("Clear Fields");
        frame.add(clearButton);

        saveButton = new JButton("Save to File");
        frame.add(saveButton);

        readButton = new JButton("Read from File");
        frame.add(readButton);

        // Button event listeners
        addRegularButton.addActionListener(e -> addRegularMember());
        addPremiumButton.addActionListener(e -> addPremiumMember());
        activateButton.addActionListener(e -> activateMembership());
        deactivateButton.addActionListener(e -> deactivateMembership());
        markAttendanceButton.addActionListener(e -> markAttendance());
        upgradePlanButton.addActionListener(e -> upgradePlan());
        calculateDiscountButton.addActionListener(e -> calculateDiscount());
        revertRegularButton.addActionListener(e -> revertRegularMember());
        revertPremiumButton.addActionListener(e -> revertPremiumToRegular());
        payDueButton.addActionListener(e -> payDueAmount());
        displayButton.addActionListener(e -> displayMembers());
        clearButton.addActionListener(e -> clearFields());
        saveButton.addActionListener(e -> saveToFile());
        readButton.addActionListener(e -> readFromFile());

        frame.setVisible(true);
    }

    /**
     * Find a member by their unique ID.
     */
    private GymMember findMemberById(int id) {
        for (GymMember m : members) {
            if (m.getId() == id) {
                return m;
            }
        }
        return null;
    }

    /**
     * Validate phone number (must be 10 digits).
     */
    private boolean isValidPhone(String phone) {
        return phone.matches("\\d{10}");
    }

    /**
     * Validate Gmail address (must end with @gmail.com).
     */
    private boolean isValidGmail(String email) {
        return email.endsWith("@gmail.com");
    }

    /**
     * Get selected date of birth from combo boxes.
     */
    private String getSelectedDOB() {
        int year = (Integer) yearComboBox.getSelectedItem();
        String month = (String) monthComboBox.getSelectedItem();
        int day = (Integer) dayComboBox.getSelectedItem();
        return day + " " + month + " " + year;
    }

    /**
     * Get selected membership start date from combo boxes.
     */
    private String getSelectedStartDate() {
        int year = (Integer) startYearComboBox.getSelectedItem();
        String month = (String) startMonthComboBox.getSelectedItem();
        int day = (Integer) startDayComboBox.getSelectedItem();
        return day + " " + month + " " + year;
    }

    /**
     * Add a new regular member after validating all fields.
     */
    private void addRegularMember() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            if (findMemberById(id) != null) {
                JOptionPane.showMessageDialog(frame, "Duplicate Member ID!");
                return;
            }
            String name = nameField.getText().trim();
            String location = locationField.getText().trim();
            String phone = phoneField.getText().trim();
            String email = emailField.getText().trim();
            String gender = maleButton.isSelected() ? "Male" : (femaleButton.isSelected() ? "Female" : "");
            String dob = getSelectedDOB();
            String startDate = getSelectedStartDate();
            String referral = referralField.getText().trim();

            if (!isValidPhone(phone)) {
                JOptionPane.showMessageDialog(frame, "Invalid phone number! Must be exactly 10 digits.");
                return;
            }
            if (!isValidGmail(email)) {
                JOptionPane.showMessageDialog(frame, "Invalid Gmail! Must end with @gmail.com");
                return;
            }

            RegularMember rm = new RegularMember(id, name, location, phone, email, gender, dob, startDate, referral);
            members.add(rm);
            JOptionPane.showMessageDialog(frame, "Regular Member Added!");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Invalid input for ID!");
        }
    }

    /**
     * Add a new premium member after validating all fields.
     */
    private void addPremiumMember() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            if (findMemberById(id) != null) {
                JOptionPane.showMessageDialog(frame, "Duplicate Member ID!");
                return;
            }
            String name = nameField.getText().trim();
            String location = locationField.getText().trim();
            String phone = phoneField.getText().trim();
            String email = emailField.getText().trim();
            String gender = maleButton.isSelected() ? "Male" : (femaleButton.isSelected() ? "Female" : "");
            String dob = getSelectedDOB();
            String startDate = getSelectedStartDate();
            String trainer = trainerField.getText().trim();

            if (!isValidPhone(phone)) {
                JOptionPane.showMessageDialog(frame, "Invalid phone number! Must be exactly 10 digits.");
                return;
            }
            if (!isValidGmail(email)) {
                JOptionPane.showMessageDialog(frame, "Invalid Gmail! Must end with @gmail.com");
                return;
            }

            PremiumMember pm = new PremiumMember(id, name, location, phone, email, gender, dob, startDate, trainer);
            members.add(pm);
            JOptionPane.showMessageDialog(frame, "Premium Member Added!");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Invalid input for ID!");
        }
    }

    /**
     * Activate a member's gym membership.
     */
    private void activateMembership() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            GymMember m = findMemberById(id);
            if (m != null) {
                m.activateMembership();
                JOptionPane.showMessageDialog(frame, "Membership Activated!");
            } else {
                JOptionPane.showMessageDialog(frame, "Member not found!");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Invalid input for ID!");
        }
    }

    /**
     * Deactivate a member's gym membership.
     */
    private void deactivateMembership() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            GymMember m = findMemberById(id);
            if (m != null) {
                m.deactivateMembership();
                JOptionPane.showMessageDialog(frame, "Membership Deactivated!");
            } else {
                JOptionPane.showMessageDialog(frame, "Member not found!");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Invalid input for ID!");
        }
    }

    /**
     * Mark attendance for a member if their membership is active.
     */
    private void markAttendance() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            GymMember m = findMemberById(id);
            if (m != null) {
                if (m.isActiveStatus()) {
                    m.markAttendance();
                    JOptionPane.showMessageDialog(frame, "Attendance Marked!");
                } else {
                    JOptionPane.showMessageDialog(frame, "Membership not active!");
                }
            } else {
                JOptionPane.showMessageDialog(frame, "Member not found!");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Invalid input for ID!");
        }
    }

    /**
     * Upgrade a regular member's plan if eligible.
     */
    private void upgradePlan() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            GymMember m = findMemberById(id);
            if (m != null && m instanceof RegularMember) {
                if (m.isActiveStatus()) {
                    String plan = (String) planComboBox.getSelectedItem();
                    String msg = ((RegularMember) m).upgradePlan(plan);
                    JOptionPane.showMessageDialog(frame, msg);
                } else {
                    JOptionPane.showMessageDialog(frame, "Membership not active!");
                }
            } else {
                JOptionPane.showMessageDialog(frame, "Regular Member not found!");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Invalid input for ID!");
        }
    }

    /**
     * Calculate and apply discount for a premium member if full payment is
     * done.
     */
    private void calculateDiscount() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            GymMember m = findMemberById(id);
            if (m != null && m instanceof PremiumMember) {
                String msg = ((PremiumMember) m).calculateDiscount();
                discountAmountField.setText(String.valueOf(((PremiumMember) m).getDiscountAmount()));
                JOptionPane.showMessageDialog(frame, msg);
            } else {
                JOptionPane.showMessageDialog(frame, "Premium Member not found!");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Invalid input for ID!");
        }
    }

    /**
     * Revert a regular member to default state.
     */
    private void revertRegularMember() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            GymMember m = findMemberById(id);
            if (m != null && m instanceof RegularMember) {
                String reason = removalReasonField.getText().trim();
                ((RegularMember) m).revertRegularMember(reason);
                JOptionPane.showMessageDialog(frame, "Regular Member reverted!");
            } else {
                JOptionPane.showMessageDialog(frame, "Regular Member not found!");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Invalid input for ID!");
        }
    }

    /**
     * Revert a premium member to default state.
     */
    private void revertPremiumMember() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            GymMember m = findMemberById(id);
            if (m != null && m instanceof PremiumMember) {
                ((PremiumMember) m).revertPremiumMember();
                JOptionPane.showMessageDialog(frame, "Premium Member reverted!");
            } else {
                JOptionPane.showMessageDialog(frame, "Premium Member not found!");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Invalid input for ID!");
        }
    }

    // Convert a premium member to a regular member with a removal reason.
    private void revertPremiumToRegular() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            GymMember m = findMemberById(id);
            if (m != null && m instanceof PremiumMember) {
                String reason = JOptionPane.showInputDialog(frame, "Enter removal reason for reverting to Regular:");
                if (reason == null || reason.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Removal reason required!");
                    return;
                }
                // Remove the premium member and add as regular
                members.remove(m);
                RegularMember rm = new RegularMember(
                        m.getId(), m.getName(), m.getLocation(), m.getPhone(), m.getEmail(),
                        m.getGender(), m.getDOB(), getSelectedStartDate(), ""
                );
                rm.revertRegularMember(reason);
                members.add(rm);
                JOptionPane.showMessageDialog(frame, "Premium member reverted to Regular member!");
            } else {
                JOptionPane.showMessageDialog(frame, "Premium Member not found!");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Invalid input for ID!");
        }
    }

    /**
     * Process payment for a premium member's due amount.
     */
    private void payDueAmount() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            double amount = Double.parseDouble(paidAmountField.getText().trim());
            GymMember m = findMemberById(id);
            if (m != null && m instanceof PremiumMember) {
                String msg = ((PremiumMember) m).payDueAmount(amount);
                JOptionPane.showMessageDialog(frame, msg);
            } else {
                JOptionPane.showMessageDialog(frame, "Premium Member not found!");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(frame, "Invalid input for ID or Amount!");
        }
    }

    // Display all members in a tabbed table (Regular and Premium).
    private void displayMembers() {
        String[] regularColumns = {"ID", "Name", "Location", "Phone", "Email", "Gender", "DOB", "Membership Start Date", "Attendance", "Loyalty Points", "Active Status", "Plan", "Price"};
        String[] premiumColumns = {"ID", "Name", "Location", "Phone", "Email", "Gender", "DOB", "Membership Start Date", "Attendance", "Loyalty Points", "Active Status", "Personal Trainer", "Paid Amount", "Full Payment", "Remaining Amount", "Discount Amount"};

        ArrayList<String[]> regularData = new ArrayList<>();
        ArrayList<String[]> premiumData = new ArrayList<>();

        for (GymMember m : members) {
            if (m instanceof RegularMember) {
                RegularMember rm = (RegularMember) m;
                String[] row = {
                    String.valueOf(rm.getId()), rm.getName(), rm.getLocation(), rm.getPhone(), rm.getEmail(), rm.getGender(),
                    rm.getDOB(), rm.getMembershipStartDate(), String.valueOf(rm.getAttendance()), String.valueOf(rm.getLoyaltyPoints()),
                    String.valueOf(rm.isActiveStatus()), rm.getPlan(), String.valueOf(rm.getPrice())
                };
                regularData.add(row);
            } else if (m instanceof PremiumMember) {
                PremiumMember pm = (PremiumMember) m;
                double remaining = pm.getPremiumCharge() - pm.getPaidAmount();
                String[] row = {
                    String.valueOf(pm.getId()), pm.getName(), pm.getLocation(), pm.getPhone(), pm.getEmail(), pm.getGender(),
                    pm.getDOB(), pm.getMembershipStartDate(), String.valueOf(pm.getAttendance()), String.valueOf(pm.getLoyaltyPoints()),
                    String.valueOf(pm.isActiveStatus()), pm.getPersonalTrainer(), String.valueOf(pm.getPaidAmount()),
                    String.valueOf(pm.getIsFullPayment()), String.valueOf(remaining), String.valueOf(pm.getDiscountAmount())
                };
                premiumData.add(row);
            }
        }

        JFrame tableFrame = new JFrame("All Members");
        tableFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        tableFrame.setSize(1000, 400);
        tableFrame.setLocationRelativeTo(frame);

        JTabbedPane tabbedPane = new JTabbedPane();

        if (!regularData.isEmpty()) {
            JTable regTable = new JTable(regularData.toArray(new String[0][0]), regularColumns);
            regTable.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
            regTable.setRowHeight(22);
            regTable.getTableHeader().setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
            tabbedPane.addTab("Regular Members", new JScrollPane(regTable));
        }

        if (!premiumData.isEmpty()) {
            JTable premTable = new JTable(premiumData.toArray(new String[0][0]), premiumColumns);
            premTable.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
            premTable.setRowHeight(22);
            premTable.getTableHeader().setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
            tabbedPane.addTab("Premium Members", new JScrollPane(premTable));
        }

        if (regularData.isEmpty() && premiumData.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "No members to display.");
        } else {
            tableFrame.add(tabbedPane);
            tableFrame.setVisible(true);
        }
    }

    // Clear all input fields and selections in the GUI.
    private void clearFields() {
        idField.setText("");
        nameField.setText("");
        locationField.setText("");
        phoneField.setText("");
        emailField.setText("");
        referralField.setText("");
        paidAmountField.setText("");
        removalReasonField.setText("");
        trainerField.setText("");
        discountAmountField.setText("");
        maleButton.setSelected(false);
        femaleButton.setSelected(false);
        planComboBox.setSelectedIndex(0);
        yearComboBox.setSelectedIndex(0);
        monthComboBox.setSelectedIndex(0);
        dayComboBox.setSelectedIndex(0);
        startYearComboBox.setSelectedIndex(0);
        startMonthComboBox.setSelectedIndex(0);
        startDayComboBox.setSelectedIndex(0);
    }

    // Save all member data to a text file.
    private void saveToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter("MemberDetails.txt"))) {
            for (GymMember m : members) {
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                PrintStream ps = new PrintStream(baos);
                PrintStream old = System.out;
                System.setOut(ps);
                m.display();
                System.out.flush();
                System.setOut(old);
                pw.println(baos.toString());
                pw.println("----------------------");
            }
            JOptionPane.showMessageDialog(frame, "Saved to file!");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(frame, "Error saving to file!");
        }
    }

    // Read member data from a file and display in tables.
    private void readFromFile() {
        try (BufferedReader br = new BufferedReader(new FileReader("MemberDetails.txt"))) {
            String[] regularColumns = {"ID", "Name", "Location", "Phone", "Email", "Gender", "DOB", "Membership Start Date", "Attendance", "Loyalty Points", "Active Status", "Plan", "Price"};
            String[] premiumColumns = {"ID", "Name", "Location", "Phone", "Email", "Gender", "DOB", "Membership Start Date", "Attendance", "Loyalty Points", "Active Status", "Personal Trainer", "Paid Amount", "Full Payment", "Remaining Amount", "Discount Amount"};

            ArrayList<String[]> regularData = new ArrayList<>();
            ArrayList<String[]> premiumData = new ArrayList<>();

            String line;
            String[] regRow = new String[regularColumns.length];
            String[] premRow = new String[premiumColumns.length];
            boolean isPremium = false;
            boolean isRegular = false;

            while ((line = br.readLine()) != null) {
                if (line.trim().equals("----------------------")) {
                    if (isPremium) {
                        premiumData.add(premRow);
                    } else if (isRegular) {
                        regularData.add(regRow);
                    }
                    regRow = new String[regularColumns.length];
                    premRow = new String[premiumColumns.length];
                    isPremium = false;
                    isRegular = false;
                } else if (line.contains(":")) {
                    String[] parts = line.split(":", 2);
                    String field = parts[0].trim();
                    String value = parts.length > 1 ? parts[1].trim() : "";

                    if (field.equalsIgnoreCase("Plan")) {
                        isRegular = true;
                    }
                    if (field.equalsIgnoreCase("Personal Trainer")) {
                        isPremium = true;
                    }

                    for (int i = 0; i < regularColumns.length; i++) {
                        if (regularColumns[i].equalsIgnoreCase(field)) {
                            regRow[i] = value;
                            break;
                        }
                    }
                    for (int i = 0; i < premiumColumns.length; i++) {
                        if (premiumColumns[i].equalsIgnoreCase(field)) {
                            premRow[i] = value;
                            break;
                        }
                    }
                }
            }

            JFrame tableFrame = new JFrame("Members from File");
            tableFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            tableFrame.setSize(1000, 400);
            tableFrame.setLocationRelativeTo(frame);

            JTabbedPane tabbedPane = new JTabbedPane();

            if (!regularData.isEmpty()) {
                JTable regTable = new JTable(regularData.toArray(new String[0][0]), regularColumns);
                regTable.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
                regTable.setRowHeight(22);
                regTable.getTableHeader().setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
                tabbedPane.addTab("Regular Members", new JScrollPane(regTable));
            }

            if (!premiumData.isEmpty()) {
                JTable premTable = new JTable(premiumData.toArray(new String[0][0]), premiumColumns);
                premTable.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 13));
                premTable.setRowHeight(22);
                premTable.getTableHeader().setFont(new Font(Font.SANS_SERIF, Font.BOLD, 14));
                tabbedPane.addTab("Premium Members", new JScrollPane(premTable));
            }

            if (regularData.isEmpty() && premiumData.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "No member data found in file.");
            } else {
                tableFrame.add(tabbedPane);
                tableFrame.setVisible(true);
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(frame, "Error reading from file!");
        }
    }

    //Main method to launch the Gym Management System GUI.
    public static void main(String[] args) {
        new GymGUI();
    }
}
