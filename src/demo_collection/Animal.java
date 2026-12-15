package demo_collection;

// Tất cả các đối tượng đều kế thừa ngầm định với Object
//public class Animal implements Comparable<Animal>{
public class Animal {
    private String name;
    private int age;

    public Animal() {
    }

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public String toString() {
        return "Name: " + name + " | Age: " + age;
    }

//    @Override
//    public int compareTo(Animal o) {
//        return o.age - this.age;
//    }
}
