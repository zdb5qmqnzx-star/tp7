package ma.formations.multiconnector.dtos.bankaccount;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import ma.formations.multiconnector.dtos.customer.CustomerDto;
import ma.formations.multiconnector.enums.AccountStatus;

public class BankAccountDto {
    private Long id;
    private String rib;
    private Double amount;
    private String createdAt;
    private AccountStatus accountStatus;
    private CustomerDto customer;
}
