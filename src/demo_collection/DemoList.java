package demo_collection;

import java.util.ArrayList;
import java.util.Scanner;

public class DemoList {
    public static void main(String[] args) {
        // List --> ArrayList, LinkedList

        // CRUD - thêm sửa xóa hiển thị phần tử

//        ArrayList<String> names = new ArrayList<>();
//        // Thêm
//        names.add("Nguyễn Văn A");
//        names.add("Trần Thị B");
//        names.add(1, "Lê Văn C");
//
//        // Cập nhật
//        names.set(1, "Phạm Văn D");
//
//        // Xóa
//        names.remove("Phạm Văn D");
//
//        // in
//        System.out.println(names);

        Scanner sc = new Scanner(System.in);
        ArrayList<Animal> animals = new ArrayList<>();

        // thêm được
        for (int i = 0; i < 2; i++) {
            // Khởi tạo
            Animal dog = new Animal();

            // Nhập giá trị
            System.out.println("Nhập tên động vật");
            dog.setName(sc.nextLine());
            System.out.println("Nhập tuổi: ");
            dog.setAge(Integer.parseInt(sc.nextLine()));

            // Hành động thêm
            animals.add(dog);
        }

//        Object


        System.out.println(animals);


    }
}
