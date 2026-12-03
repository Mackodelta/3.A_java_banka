import Currency.CurrencyType;
import accounts.*;
import accounts.accountFactories.BussinessAccountFactory;
import accounts.accountFactories.CurrentAccountFactory;
import accounts.accountFactories.SavingsAccountFactory;
import accounts.accountFactories.StudentAccountFactory;
import com.google.inject.Inject;
import creditCards.CreditCard;
import creditCards.CreditCardFactory;
import interest.InterestService;
import people.Owner;
import transfers.*;

import java.util.ArrayList;
import java.util.List;

public class App {
    private final TransferLoggerService loggerService;
    private final WithdrawService withdrawService;
    private final TransferService transferService;
    private final CurrentAccountFactory currentAccountFactory;
    private final BussinessAccountFactory bussinessAccountFactory;
    private final SavingsAccountFactory savingsAccountFactory;
    private final StudentAccountFactory studentAccountFactory;
    private final CreditCardFactory creditCardFactory;
    private final AccountService accountService;
    private final InterestService interestService;

    @Inject
    public App(TransferLoggerService loggerService,
               WithdrawService withdrawService,
               TransferService transferService,
               CurrentAccountFactory currentAccountFactory,
               BussinessAccountFactory bussinessAccountFactory,
               SavingsAccountFactory savingsAccountFactory,
               StudentAccountFactory studentAccountFactory,
               CreditCardFactory creditCardFactory,
               AccountService accountService,
               InterestService interestService) {
        this.loggerService = loggerService;
        this.withdrawService = withdrawService;
        this.transferService = transferService;
        this.currentAccountFactory = currentAccountFactory;
        this.bussinessAccountFactory = bussinessAccountFactory;
        this.savingsAccountFactory = savingsAccountFactory;
        this.studentAccountFactory = studentAccountFactory;
        this.creditCardFactory = creditCardFactory;
        this.accountService = accountService;
        this.interestService = interestService;
    }

    public void run() {
        Owner owner = new Owner("Tomas", "Pesek");

        List<BankAccount> accounts = new ArrayList<>();

        BankAccount bankAccount = currentAccountFactory.create(owner, 100, CurrencyType.CZK);
        accounts.add(bankAccount);

        BankAccount studentAccount = studentAccountFactory.create(owner, 100);
        accounts.add(studentAccount);

        BankAccount robuxAccount = savingsAccountFactory.create(owner, 1000, CurrencyType.ROBUX);
        accounts.add(robuxAccount);
        accountService.register(robuxAccount);

        for (BankAccount account : accounts) {
            if (account instanceof InterestPoint) {
                ((InterestPoint) account).calculateInterest();
            }
        }

        for (BankAccount account : accounts) {
            if (account instanceof StudentAccount overrideAccount) {
                System.out.println("school: " + overrideAccount.getSchool());
            }
        }

        withdrawService.addToBalance(bankAccount, 300);
        withdrawService.addToBalance(bankAccount, 100);
        withdrawService.withdraw(bankAccount, 200);
        System.out.println("balance: " + bankAccount.formatBalance(CurrencyType.ROBUX));
        loggerService.printStatement(bankAccount, CurrencyType.ROBUX);

        transferService.transfer(bankAccount, robuxAccount, 100);
        System.out.println("balance: " + robuxAccount.formatBalance(CurrencyType.CZK));

        CreditCard creditCard = creditCardFactory.create(owner, 500);
        withdrawService.addToBalance(creditCard, 1000);
        withdrawService.withdraw(creditCard, 100);

        System.out.println("balance: " + bankAccount.getBalance());

        while (true){
            interestService.applyInterest();
            loggerService.printStatement(robuxAccount, CurrencyType.CZK);
            try {
                Thread.sleep(60_000);
            } catch (InterruptedException e) {
                break;
            }
        }

    }
}
