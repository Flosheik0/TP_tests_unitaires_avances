package tp.task;

public class Person {

    private final String name;
    private final int age;
    private  Address address;

    public Person (String name, int age) {
        this(name, age, null);
    }

    public Person(String name, int age, Address address) {
        super();
        this.name = name;
        this.age = age;
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }
}