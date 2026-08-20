public class LoanProcessingSystem {
    
    public String evaluateLoan(String customerId, int age, double monthlySalary, double existingLoan, 
                               int creditScore, String employmentType, double requestedAmount, int tenureMonths) {
        
        if (monthlySalary <= 0 || requestedAmount <= 0 || tenureMonths <= 0) {
            return "REJECTED: Invalid Financial Input Parameters";
        }
        
        if (age < 21 || age > 60) {
            return "REJECTED: Age Outside Eligible Bounds (Must be 21-60)";
        }
        
        if (creditScore < 600) {
            return "REJECTED: Poor Credit Score";
        }
        
        if (existingLoan > (monthlySalary * 36)) {
            return "REJECTED: Existing Debt Level Exceeds Maximum Risk Cap";
        }

        double annualInterestRate;
        if (creditScore >= 750) {
            annualInterestRate = 8.5;
        } else if (creditScore >= 650) {
            annualInterestRate = 11.0;
        } else {
            annualInterestRate = 14.5;
        }

        if (employmentType.equalsIgnoreCase("SELF_EMPLOYED")) {
            annualInterestRate += 1.0;
        }

        double totalInterest = requestedAmount * (annualInterestRate / 100.0) * (tenureMonths / 12.0);
        double totalRepayable = requestedAmount + totalInterest;
        double proposedMonthlyEMI = totalRepayable / tenureMonths;

        double estimatedExistingMonthlyDebt = existingLoan * 0.03;
        double totalMonthlyObligations = estimatedExistingMonthlyDebt + proposedMonthlyEMI;
        
        double debtToIncomeRatio = (totalMonthlyObligations / monthlySalary) * 100;

        if (debtToIncomeRatio > 50.0) {
            return String.format("REJECTED: High Debt-to-Income Ratio (DTI: %.1f%% exceeds 50%% cap)", debtToIncomeRatio);
        }

        double maxEligibleAmount = monthlySalary * 15;
        if (requestedAmount > maxEligibleAmount) {
            return String.format("REJECTED: Requested Amount Exceeds Eligible Salary Cap of Rs. %.2f", maxEligibleAmount);
        }

        return String.format("SUCCESS: Approved | Rate: %.1f%% | Monthly EMI: Rs. %.2f | DTI: %.1f%%", 
                             annualInterestRate, proposedMonthlyEMI, debtToIncomeRatio);
    }

    public static void main(String[] args) {
        System.out.println("======================================================");
        System.out.println("    BANKING LOAN PROCESSING SYSTEM: DEV SIMULATION    ");
        System.out.println("======================================================");
        LoanProcessingSystem system = new LoanProcessingSystem();
        String result = system.evaluateLoan("CUST-901", 30, 60000.0, 50000.0, 780, "SALARIED", 200000.0, 24);
        System.out.println("Status: " + result);
    }
}
