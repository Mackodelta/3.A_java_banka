package interest;

import accounts.AccountService;
import accounts.BankAccount;
import accounts.SavingsAccount;
import com.google.inject.Inject;
import com.google.inject.name.Named;
import notifiers.Notifier;
import transfers.WithdrawService;

public class InterestService {
    private final AccountService accountService;
    private final InterestCalculationService calculationService;
    private final WithdrawService withdrawService;   // připisuje a zapisuje transakci
    private final Notifier notifier;

    @Inject
    public InterestService(AccountService accountService,
                           InterestCalculationService calculationService,
                           WithdrawService withdrawService,
                           @Named("console") Notifier notifier) {
        this.accountService = accountService;
        this.calculationService = calculationService;
        this.withdrawService = withdrawService;
        this.notifier = notifier;
    }

    public void applyInterest() {
        for (BankAccount account : accountService.getAllAccounts()) {
            if (account instanceof SavingsAccount savings) {
                InterestResult r = calculationService.calculate(savings);
                withdrawService.addToBalance(savings, r.netAmount());   // zápis vkladu
                notifier.notify(String.format(
                        "Úrok %s: %.2f, daň %.2f, připsáno %.2f %s",
                        savings.getAccountNumber(), r.interest(), r.tax(),
                        r.netAmount(), savings.getCurrency()));
            }
        }
    }
}
