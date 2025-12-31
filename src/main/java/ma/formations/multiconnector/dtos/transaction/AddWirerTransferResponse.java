package ma.formations.multiconnector.dtos.transaction;

public class AddWirerTransferResponse {
    private String message;
    private TransactionDto transactionFrom;
    private TransactionDto transactionTo;

    public AddWirerTransferResponse() {
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public TransactionDto getTransactionFrom() {
        return transactionFrom;
    }

    public void setTransactionFrom(TransactionDto transactionFrom) {
        this.transactionFrom = transactionFrom;
    }

    public TransactionDto getTransactionTo() {
        return transactionTo;
    }

    public void setTransactionTo(TransactionDto transactionTo) {
        this.transactionTo = transactionTo;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private AddWirerTransferResponse response = new AddWirerTransferResponse();

        public Builder message(String message) {
            response.setMessage(message);
            return this;
        }

        public Builder transactionFrom(TransactionDto transactionFrom) {
            response.setTransactionFrom(transactionFrom);
            return this;
        }

        public Builder transactionTo(TransactionDto transactionTo) {
            response.setTransactionTo(transactionTo);
            return this;
        }

        public AddWirerTransferResponse build() {
            return response;
        }
    }
}
