package ma.formations.multiconnector.dtos.customer;

public class AddCustomerRequest {
    private String username;
    private String identityRef;
    private String firstname;
    private String lastname;

    public AddCustomerRequest() {
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getIdentityRef() {
        return identityRef;
    }

    public void setIdentityRef(String identityRef) {
        this.identityRef = identityRef;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private AddCustomerRequest request = new AddCustomerRequest();

        public Builder username(String username) {
            request.setUsername(username);
            return this;
        }

        public Builder identityRef(String identityRef) {
            request.setIdentityRef(identityRef);
            return this;
        }

        public Builder firstname(String firstname) {
            request.setFirstname(firstname);
            return this;
        }

        public Builder lastname(String lastname) {
            request.setLastname(lastname);
            return this;
        }

        public AddCustomerRequest build() {
            return request;
        }
    }
}
