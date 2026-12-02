package accounts.accountFactories;

import Currency.CurrencyType;
import accounts.*;
import com.google.inject.Inject;
import com.google.inject.name.Named;
import notifiers.Notifier;
import people.Owner;

import java.util.Objects;
import java.util.UUID;

public class BussinessAccountFactory implements BankAccountFactory{
    private final AccountNumberGeneratorFactory generatorFactory;
    private final Notifier notifier;

    @Inject
    public BussinessAccountFactory(@Named("email") Notifier notifier, AccountNumberGeneratorFactory generatorFactory) {
        this.notifier = Objects.requireNonNull(notifier, "notifier must not be null");
        this.generatorFactory = Objects.requireNonNull(generatorFactory, "generatorFactory must not be null");
    }

    @Override
    public BankAccount create(Owner owner, double balance, CurrencyType currency) {
        AccountNumberGenerator generator = generatorFactory.createSimpleLogger();
        String uuid = UUID.randomUUID().toString();
        String accNum = generator.generate();
        return new BusinessAccount(uuid, accNum, owner, balance, currency);
    }
}
