package creditCards;

import people.Owner;

public class CreditCardFactory {
    public CreditCard create(Owner owner, double balance) {
        return new CreditCard(owner, balance);
    }


    public CreditCard createDefault(Owner owner) {
        return new CreditCard(owner, 0.0);
    }
}
