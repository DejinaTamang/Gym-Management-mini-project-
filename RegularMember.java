public class RegularMember extends GymMember {
    // Plan and upgrade details
    private final int attendanceLimit;
    private boolean isEligibleForUpgrade;
    private String removalReason;
    private String referralSource;
    private String plan;
    private double price;

    // Constructor to initialize regular member details
    public RegularMember(int id, String name, String location, String phone, String email, String gender, String DOB, String membershipStartDate, String referralSource) {
        super(id, name, location, phone, email, gender, DOB, membershipStartDate);
        this.attendanceLimit = 30;
        this.isEligibleForUpgrade = false;
        this.plan = "basic";
        this.price = 6500;
        this.removalReason = "";
        this.referralSource = referralSource;
    }

    // Getter methods for RegularMember-specific fields
    public int getAttendanceLimit() { return attendanceLimit; }
    public boolean getIsEligibleForUpgrade() { return isEligibleForUpgrade; }
    public String getRemovalReason() { return removalReason; }
    public String getReferralSource() { return referralSource; }
    public String getPlan() { return plan; }
    public double getPrice() { return price; }

    // Mark attendance and check for upgrade eligibility
    @Override
    public void markAttendance() {
        if (activeStatus) {
            attendance++;
            loyaltyPoints += 5;
            if (attendance >= attendanceLimit) {
                isEligibleForUpgrade = true;
            }
        }
    }

    // Get the price for a given plan
    public double getPlanPrice(String plan) {
        if (plan == null) return -1;
        switch (plan.toLowerCase()) {
            case "basic": return 6500;
            case "standard": return 12500;
            case "deluxe": return 18500;
            default: return -1;
        }
    }

    // Upgrade the member's plan if eligible
    public String upgradePlan(String newPlan) {
        if (!isEligibleForUpgrade) {
            return "Not eligible for upgrade yet. Attend at least " + attendanceLimit + " times.";
        }
        if (newPlan == null) {
            return "Invalid plan selected.";
        }
        String currentPlan = plan.toLowerCase();
        String targetPlan = newPlan.toLowerCase();

        // Only allow upgrade to the next plan
        if (currentPlan.equals("basic") && targetPlan.equals("standard")) {
            // allowed
        } else if (currentPlan.equals("standard") && targetPlan.equals("deluxe")) {
            // allowed
        } else if (currentPlan.equals(targetPlan)) {
            return "Already on this plan.";
        } else {
            return "You can only upgrade to the next plan. (Basic → Standard → Deluxe)";
        }

        double newPrice = getPlanPrice(targetPlan);
        if (newPrice == -1) {
            return "Invalid plan selected.";
        }
        plan = targetPlan;
        price = newPrice;
        isEligibleForUpgrade = false; // Reset after upgrade
        attendance = 0; // Optionally reset attendance after upgrade
        return "Plan upgraded to " + newPlan + " successfully! Attend " + attendanceLimit + " times to upgrade again.";
    }

    // Revert the member to default state and record removal reason
    public void revertRegularMember(String removalReason) {
        super.resetMember();
        this.isEligibleForUpgrade = false;
        this.plan = "basic";
        this.price = 6500;
        this.removalReason = removalReason;
    }

    // Display regular member details including plan and price
    @Override
    public void display() {
        super.display();
        System.out.println("Plan: " + plan);
        System.out.println("Price: " + price);
        if (!removalReason.isEmpty()) {
            System.out.println("Removal Reason: " + removalReason);
        }
    }
}