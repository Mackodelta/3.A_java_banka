package accounts.accountFactories;

import Currency.CurrencyType;
import accounts.*;
import com.google.inject.Inject;
import com.google.inject.name.Named;
import notifiers.Notifier;
import people.Owner;

import java.util.Objects;
import java.util.UUID;

public class CurrentAccountFactory implements BankAccountFactory {
    private final AccountNumberGeneratorFactory generatorFactory;
    private final Notifier notifier;

    @Inject
    public CurrentAccountFactory(@Named("email") Notifier notifier, AccountNumberGeneratorFactory generatorFactory) {
        this.notifier = Objects.requireNonNull(notifier, "notifier must not be null");
        this.generatorFactory = Objects.requireNonNull(generatorFactory, "generatorFactory must not be null");
    }

    @Override
    public BankAccount create(Owner owner, double balance, CurrencyType currency) {
        AccountNumberGenerator generator = generatorFactory.createSimpleLogger();
        CurrentAccount account = new CurrentAccount(owner, balance, currency);
        account.setAccountNumber(generator.generate());
        return account;
    }
}
