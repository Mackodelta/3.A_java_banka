package di;

import accounts.AccountCreationLogger;
import accounts.BankAccount;
import accounts.SimpleAccountCreationLogger;
import accounts.TimestampedAccountCreationLogger;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.name.Names;
import notifiers.ConsoleNotifier;
import notifiers.EmailNotifier;
import notifiers.Notifier;
import transfers.Transaction;

import java.util.ArrayList;
import java.util.List;

public class BankModule extends AbstractModule {
    @Override
    public void configure(){
        bind(Notifier.class).annotatedWith(Names.named("console")).to(ConsoleNotifier.class);
        bind(Notifier.class).annotatedWith(Names.named("email")).to(EmailNotifier.class);
        bind(AccountCreationLogger.class).annotatedWith(Names.named("simple")).to(SimpleAccountCreationLogger.class);
        bind(AccountCreationLogger.class).annotatedWith(Names.named("timestamped")).to(TimestampedAccountCreationLogger.class);
        bindConstant().annotatedWith(Names.named("school")).to("gg");
    }

    @Provides
    @Singleton
    List<Transaction> provideTransactions(){
        return new ArrayList<>();
    }

    @Provides
    @Singleton
    List<BankAccount> provideAccounts() {
        return new ArrayList<>();
    }
}
