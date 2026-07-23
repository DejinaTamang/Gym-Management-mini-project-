public class PremiumMember extends GymMember {
    // Premium member-specific fields
    private final double premiumCharge;
    private String personalTrainer;
    private boolean isFullPayment;
    private double paidAmount;
    private double discountAmount;

    // Constructor to initialize premium member details
    public PremiumMember(int id, String name, String location, String phone, String email, String gender, String DOB, String membershipStartDate, String personalTrainer) {
        super(id, name, location, phone, email, gender, DOB, membershipStartDate);
        this.premiumCharge = 50000;
        this.personalTrainer = personalTrainer;
        this.isFullPayment = false;
        this.paidAmount = 0;
        this.discountAmount = 0;
    }

    // Getter methods for PremiumMember-specific fields
    public double getPremiumCharge() { return premiumCharge; }
    public String getPersonalTrainer() { return personalTrainer; }
    public boolean getIsFullPayment() { return isFullPayment; }
    public double getPaidAmount() { return paidAmount; }
    public double getDiscountAmount() { return discountAmount; }

    // Mark attendance and add loyalty points
    @Override
    public void markAttendance() {
        if (activeStatus) {
            attendance++;
            loyaltyPoints += 10;
        }
    }

    // Process payment for premium membership
    public String payDueAmount(double amount) {
        if (isFullPayment) {
            return "Payment already completed.";
        }
        if (paidAmount + amount > premiumCharge) {
            return "Payment exceeds premium charge.";
        }
        paidAmount += amount;
        if (paidAmount == premiumCharge) {
            isFullPayment = true;
        } else {
            isFullPayment = false;
        }
        double remaining = premiumCharge - paidAmount;
        return "Payment successful. Remaining amount: " + remaining;
    }

    // Calculate discount if full payment is done
    public String calculateDiscount() {
        if (isFullPayment) {
            discountAmount = premiumCharge * 0.10;
            return "Discount applied: " + discountAmount;
        } else {
            return "Full payment not completed. No discount.";
        }
    }

    // Revert premium member to default state
    public void revertPremiumMember() {
        super.resetMember();
        this.personalTrainer = "";
        this.isFullPayment = false;
        this.paidAmount = 0;
        this.discountAmount = 0;
    }

    // Display premium member details
    @Override
    public void display() {
        super.display();
        System.out.println("Personal Trainer: " + personalTrainer);
        System.out.println("Paid Amount: " + paidAmount);
        System.out.println("Full Payment: " + isFullPayment);
        double remaining = premiumCharge - paidAmount;
        System.out.println("Remaining Amount: " + remaining);
        if (isFullPayment) {
            System.out.println("Discount Amount: " + discountAmount);
        }
    }
}