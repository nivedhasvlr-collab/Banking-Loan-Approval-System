public class LoanProcessingQA {

    static void verifyRule(int testNum, String description, String systemOutput, String expectedKeyword) {
        System.out.println("----------------------------------------------------------------------");
        System.out.println("Test Case " + testNum + ": " + description);
        System.out.println("  System Engine Output: " + systemOutput);
        
        if (systemOutput.toLowerCase().contains(expectedKeyword.toLowerCase())) {
            System.out.println("  VERIFICATION STATUS: [ PASS ] ✅");
        } else {
            System.out.println("  VERIFICATION STATUS: [ FAIL ] ❌");
        }
    }

    public static void main(String[] args) {
        System.out.println("======================================================================");
        System.out.println("       AUTOMATED QUALITY ASSURANCE SUITE: LOAN CORE ENGINE CHECK      ");
        System.out.println("======================================================================\n");

        LoanProcessingSystem engine = new LoanProcessingSystem();

        String r1 = engine.evaluateLoan("C_01", 35, 80000.0, 0.0, 800, "SALARIED", 300000.0, 36);
        verifyRule(1, "Verify standard authorized loan parameters", r1, "Approved");

        String r2 = engine.evaluateLoan("C_02", 19, 50000.0, 0.0, 700, "SALARIED", 100000.0, 12);
        verifyRule(2, "Intercept applications falling below age eligibility limits (Age: 19)", r2, "Age Outside Eligible Bounds");

        String r2b = engine.evaluateLoan("C_02B", 65, 50000.0, 0.0, 700, "SALARIED", 100000.0, 12);
        verifyRule(3, "Intercept applications falling above age eligibility limits (Age: 65)", r2b, "Age Outside Eligible Bounds");

        String r3 = engine.evaluateLoan("C_03", 30, -5000.0, 0.0, 750, "SALARIED", 100000.0, 24);
        verifyRule(4, "Trap corrupt or negative math balance strings gracefully", r3, "Invalid Financial Input");

        String r4 = engine.evaluateLoan("C_04", 40, 45000.0, 0.0, 550, "SALARIED", 150000.0, 24);
        verifyRule(5, "Reject applicants presenting a high subprime credit risk tier (Score: 550)", r4, "Poor Credit Score");

        String r5 = engine.evaluateLoan("C_05", 32, 40000.0, 1500000.0, 700, "SALARIED", 100000.0, 12);
        verifyRule(6, "Block clients whose total existing debt pooling leverage violates risk caps", r5, "Existing Debt Level");

        String r6 = engine.evaluateLoan("C_06", 28, 30000.0, 200000.0, 720, "SALARIED", 250000.0, 12);
        verifyRule(7, "Reject configurations creating dangerous post-EMI DTI leverage over 50%", r6, "High Debt-to-Income");

        String r7 = engine.evaluateLoan("C_07", 34, 90000.0, 0.0, 760, "SELF_EMPLOYED", 200000.0, 12);
        verifyRule(8, "Vary pricing interest calculation margins based on employment classification", r7, "Rate: 9.5%");

        String r8 = engine.evaluateLoan("C_08", 45, 20000.0, 0.0, 720, "SALARIED", 400000.0, 24);
        verifyRule(9, "Enforce strict salary multiplier ceiling boundaries on requested amounts", r8, "Exceeds Eligible Salary Cap");
    }
}
