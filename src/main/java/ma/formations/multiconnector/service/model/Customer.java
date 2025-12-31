package ma.formations.multiconnector.service.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Customer extends User {
    private String identityRef;
    @OneToMany(mappedBy = "customer")
    private List<BankAccount> bankAccounts;

    public Customer() {
    }

    public String getIdentityRef() {
        return identityRef;
    }

    public void setIdentityRef(String identityRef) {
        this.identityRef = identityRef;
    }

    public List<BankAccount> getBankAccounts() {
        return bankAccounts;
    }

    public void setBankAccounts(List<BankAccount> bankAccounts) {
        this.bankAccounts = bankAccounts;
    }
}
