package ie.atu.lab9;

public class Customer implements Printable {

    private String name;
    private String email;

    public Customer(String name, String email)
    {
        this.name = name;
        this.email = email;
    }

    public String getName() {return name;}

    public String getEmail() {return email;}

    @Override
    public String getDisplayText() {
        return "Customer: " + name + " | Email: " + email;
    }

}
