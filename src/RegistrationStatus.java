public class RegistrationStatus {
    public static void main(String[] args) {
        // Store values
        int age = 19;
        double baseMarks = 80.0;
        double bonusMarks = 10.0;
        boolean feesPaid = true;
        // Calculate final score
        double finalScore = baseMarks + bonusMarks;

        // Check registration conditions
        if (age >= 18 && finalScore >= 85 && feesPaid) {
            System.out.println("✅ Registration Confirmed!");
        } else {
            System.out.println("❌ Registration Denied!");
        }

        // Just to show details
        System.out.println("Age: " + age);
        System.out.println("Base Marks: " + baseMarks);
        System.out.println("Bonus Marks: " + bonusMarks);
        System.out.println("Final Score: " + finalScore);
        System.out.println("Fees Paid: " + feesPaid);
    }
}
