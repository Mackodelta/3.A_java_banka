package accounts.accountFactories;

import Currency.CurrencyType;
import accounts.*;
import com.google.inject.Inject;
import com.google.inject.name.Named;
import notifiers.Notifier;
import people.Owner;

import java.util.Objects;

public class StudentAccountFactory implements BankAccountFactory {
    private final String school;
    private final AccountNumberGeneratorFactory generatorFactory;
    private final Notifier notifier;


    @Inject
    public StudentAccountFactory(@Named("email") Notifier notifier, @Named("school") String school,
                                 AccountNumberGeneratorFactory generatorFactory) {
        this.notifier = Objects.requireNonNull(notifier, "notifier must not be null");
        this.school = Objects.requireNonNull(school, "school must not be null");
        this.generatorFactory = Objects.requireNonNull(generatorFactory, "generatorFactory must not be null");
    }

    @Override
    public StudentAccount create(Owner owner, double balance, CurrencyType currency) {
        AccountNumberGenerator generator = generatorFactory.createSimpleLogger();
        StudentAccount account = new StudentAccount(owner, this.school, balance, currency);
        account.setAccountNumber(generator.generate());
        return account;
    }
}
