package accounts;

import com.google.inject.Inject;
import com.google.inject.Singleton;

import java.util.Collections;
import java.util.List;

@Singleton
public class AccountService {
    private final List<BankAccount> accounts;

    @Inject
    public AccountService(List<BankAccount> accounts){
        this.accounts = accounts;
    }
    public void register(BankAccount account){
        accounts.add(account);
    }

    public List<BankAccount> getAllAccounts(){
        return Collections.unmodifiableList(accounts);
    }
}
