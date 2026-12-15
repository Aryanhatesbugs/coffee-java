package coffee.OOPS.encap.CompleteExample;


public final class Address {

    private final String city;
    private final String country;

    public Address(String city, String country) {

        if (city == null || city.isBlank()) {
            throw new IllegalArgumentException("Invalid city");
        }

        if (country == null || country.isBlank()) {
            throw new IllegalArgumentException("Invalid country");
        }

        this.city = city;
        this.country = country;
    }

    public String getCity() {
        return city;
    }

    public String getCountry() {
        return country;
    }

    @Override
    public String toString() {
        return city + ", " + country;
    }
}