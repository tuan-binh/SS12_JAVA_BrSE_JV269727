package demo_generic;

// Generic tại Clas
public class Person<T> {
    private T phone;

    public Person() {
    }

    public Person(T phone) {
        this.phone = phone;
    }

    public T getPhone() {
        return phone;
    }

    public void setPhone(T phone) {
        this.phone = phone;
    }
}
