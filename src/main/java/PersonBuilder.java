public class PersonBuilder {
    protected String name;
    protected String surname;
    protected int age;
    protected String city;

    public PersonBuilder setName(String name) {
        this.name = name;
        return this;
    }
    public PersonBuilder setSurname(String surname) {
        this.surname = surname;
        return this;
    }
    public PersonBuilder setAge(int age) {
        if (age < 0)
            throw new IllegalStateException("Нельзя установить возраст < 0, передан возраст " + age);
        this.age = age;
        return this;
    }
    public PersonBuilder setAddress(String address) {
        this.city = address;
        return this;
    }

    public Person build() {
        if (this.name == null || this.name.equals("") ||
            this.surname == null || this.surname.equals(""))
            throw new IllegalStateException("Не указаны имя или фамилия");
        Person p = new Person(this.name, this.surname);
        for (int i = 0; i <= this.age; i++) {
            p.happyBirthday();
        }
        p.setAddress(this.city);
        return p;
    }
}
