import java.util.Objects;
import java.util.OptionalInt;

public class Person {
    protected final String name;
    protected final String surname;
    protected int age;
    protected String city;


    public Person(String name, String surname) {
        this.name = name;
        this.surname = surname;
        this.age = -1;
    }

    public Person(String name, String surname, int age) {
        this.name = name;
        this.surname = surname;
        this.age = age;
    }

    public boolean hasAge() {
        return this.age >= 0;
    }

    public boolean hasAddress() {
        return this.city != null && !this.city.equals("");
    }

    public String getName() {
        return this.name;
    }

    public String getSurname() {
        return this.surname;
    }

    public OptionalInt getAge() {
        if (this.age < 0)
            return OptionalInt.empty();
        return OptionalInt.of(this.age);
    }

    public String getAddress() {
        return this.city;
    }

    public void setAddress(String address) {
        this.city = address;
    }

    public void happyBirthday() {
        this.age++;
    }

    public PersonBuilder newChildBuilder() {
        PersonBuilder b = new PersonBuilder()
                .setSurname(this.surname)
                .setAddress(this.city)
                .setAge(0);
        return b;
    }

    @Override
    public String toString() {
        return this.surname + " " + this.name + ", aged " + this.age + ", lives in " + this.city;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.surname, this.name);
    }
}