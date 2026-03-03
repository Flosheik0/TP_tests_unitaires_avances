package tp.task;

public class Address {

    private final String city;
    private final String country;

    public Address(String city, String country) {
        super();
        this.city = city;
        this.country = country;
    }

    public String getCity() {
        return city;
    }

    public String getCountry() {
        return country;
    }
}