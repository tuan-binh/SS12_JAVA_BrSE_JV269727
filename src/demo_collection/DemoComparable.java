package demo_collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class DemoComparable {
    public static void main(String[] args) {
        List<Animal> animals = new ArrayList<>();
        animals.add(new Animal("husky",5));
        animals.add(new Animal("Mèo ai cập", 5));
        animals.add(new Animal("Voi ma mút", 10));
        animals.add(new Animal("Sư tử", 7));
        System.out.println("Trước: ");
        for (Animal animal : animals) {
            System.out.println(animal);
        }

        // Kích hoạt được sắp xếp mảng
        // tìm hiểu về nhiều thuật toán sắp xếp
        // quick sort
        Collections.sort(animals, Comparator.comparing(Animal::getAge));

        System.out.println("Sau: ");
        for (Animal animal : animals) {
            System.out.println(animal);
        }

        // Comparable - sẽ sắp xếp trong những bài toán cứng (không đổi)
        // Comparator - sẽ sắp xếp trong những bài toán có tính động (có thể thay đổi được nhiều dựa vào nhiều trường hợp)
    }
}
