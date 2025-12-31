package ma.formations.multiconnector.dtos.bankaccount;

public class AddBankAccountRequest {
    private String rib;
    private Double amount;
    private String customerIdentityRef;

    public AddBankAccountRequest() {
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

    public String getCustomerIdentityRef() {
        return customerIdentityRef;
    }

    public void setCustomerIdentityRef(String customerIdentityRef) {
        this.customerIdentityRef = customerIdentityRef;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private AddBankAccountRequest request = new AddBankAccountRequest();

        public Builder rib(String rib) {
            request.setRib(rib);
            return this;
        }

        public Builder amount(Double amount) {
            request.setAmount(amount);
            return this;
        }

        public Builder customerIdentityRef(String customerIdentityRef) {
            request.setCustomerIdentityRef(customerIdentityRef);
            return this;
        }

        public AddBankAccountRequest build() {
            return request;
        }
    }

}

    