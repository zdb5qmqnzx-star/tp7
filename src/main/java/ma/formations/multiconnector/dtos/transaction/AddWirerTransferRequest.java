package ma.formations.multiconnector.dtos.transaction;

public class AddWirerTransferRequest {
    private String ribFrom;
    private String ribTo;
    private Double amount;
    private String username;

    public AddWirerTransferRequest() {
    }

    public String getRibFrom() {
        return ribFrom;
    }

    public void setRibFrom(String ribFrom) {
        this.ribFrom = ribFrom;
    }

    public String getRibTo() {
        return ribTo;
    }

    public void setRibTo(String ribTo) {
        this.ribTo = ribTo;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private AddWirerTransferRequest request = new AddWirerTransferRequest();

        public Builder ribFrom(String ribFrom) {
            request.setRibFrom(ribFrom);
            return this;
        }

        public Builder ribTo(String ribTo) {
            request.setRibTo(ribTo);
            return this;
        }

        public Builder amount(Double amount) {
            request.setAmount(amount);
            return this;
        }

        public Builder username(String username) {
            request.setUsername(username);
            return this;
        }

        public AddWirerTransferRequest build() {
            return request;
        }
    }
}
