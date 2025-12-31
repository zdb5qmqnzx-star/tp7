package ma.formations.multiconnector.service.model;

import jakarta.persistence.*;
import ma.formations.multiconnector.enums.AccountStatus;
import java.util.Date;
import java.util.List;

@Entity
public class BankAccount {
    @Id
    @GeneratedValue
    private Long id;
    private String rib;
    private Double amount;
    private Date createdAt;
    @Enumerated(EnumType.STRING)
    private AccountStatus accountStatus;
    @ManyToOne
    private Customer customer;
    @OneToMany(mappedBy = "bankAccount")
    private List<BankAccountTransaction> bankAccountTransactionList;

    public BankAccount() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRib() {
        return rib;
    }

    public void setRib(String rib) {
        this.rib = rib;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public AccountStatus getAccountStatus() {
        return accountStatus;
    }

    public void setAccountStatus(AccountStatus accountStatus) {
        this.accountStatus = accountStatus;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public List<BankAccountTransaction> getBankAccountTransactionList() {
        return bankAccountTransactionList;
    }

    public void setBankAccountTransactionList(List<BankAccountTransaction> bankAccountTransactionList) {
        this.bankAccountTransactionList = bankAccountTransactionList;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private BankAccount account = new BankAccount();

        public Builder id(Long id) {
            account.setId(id);
            return this;
        }

        public Builder rib(String rib) {
            account.setRib(rib);
            return this;
        }

        public Builder amount(Double amount) {
            account.setAmount(amount);
            return this;
        }

        public Builder createdAt(Date createdAt) {
            account.setCreatedAt(createdAt);
            return this;
        }

        public Builder accountStatus(AccountStatus accountStatus) {
            account.setAccountStatus(accountStatus);
            return this;
        }

        public Builder customer(Customer customer) {
            account.setCustomer(customer);
            return this;
        }

        public BankAccount build() {
            return account;
        }
    }
}
