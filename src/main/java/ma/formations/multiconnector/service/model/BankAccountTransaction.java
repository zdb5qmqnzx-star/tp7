package ma.formations.multiconnector.service.model;

import jakarta.persistence.*;
import ma.formations.multiconnector.enums.TransactionType;
import java.util.Date;

@Entity
public class BankAccountTransaction {
    @Id
    @GeneratedValue
    private Long id;
    private Date createdAt;
    @Enumerated(EnumType.STRING)
    private TransactionType transactionType;
    private Double amount;
    @ManyToOne
    private BankAccount bankAccount;
    @ManyToOne
    private User user;

    public BankAccountTransaction() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(TransactionType transactionType) {
        this.transactionType = transactionType;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public BankAccount getBankAccount() {
        return bankAccount;
    }

    public void setBankAccount(BankAccount bankAccount) {
        this.bankAccount = bankAccount;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private BankAccountTransaction transaction = new BankAccountTransaction();

        public Builder id(Long id) {
            transaction.setId(id);
            return this;
        }

        public Builder createdAt(Date createdAt) {
            transaction.setCreatedAt(createdAt);
            return this;
        }

        public Builder transactionType(TransactionType transactionType) {
            transaction.setTransactionType(transactionType);
            return this;
        }

        public Builder amount(Double amount) {
            transaction.setAmount(amount);
            return this;
        }

        public Builder bankAccount(BankAccount bankAccount) {
            transaction.setBankAccount(bankAccount);
            return this;
        }

        public Builder user(User user) {
            transaction.setUser(user);
            return this;
        }

        public BankAccountTransaction build() {
            return transaction;
        }
    }
}
