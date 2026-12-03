package interest;

import accounts.SavingsAccount;

public class InterestCalculationService {
    private static final double INTEREST_RATE = 0.005; // 0,5 % za období
    private static final double TAX_RATE = 0.15;       // srážková daň z úroků v ČR

    public InterestResult calculate(SavingsAccount account) {
        double interest = account.getBalance() * INTEREST_RATE;
        double tax = interest * TAX_RATE;
        return new InterestResult(interest, tax, interest - tax);
    }
}
