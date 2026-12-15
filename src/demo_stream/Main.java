package demo_stream;

import demo_collection.Animal;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Animal> animals = new ArrayList<>();
        animals.add(new Animal("husky",5));
        animals.add(new Animal("Mèo ai cập", 5));
        animals.add(new Animal("Voi ma mút", 10));
        animals.add(new Animal("Sư tử", 7));

        // Mục tiêu biến đổi nó về mảng tên
        // Mở stream
        boolean isExist = animals.stream()
                // những hành động trung gian
                .map(s -> s.getName())
                // nhưng hành động kết thúc
                .noneMatch(s -> s.equals("husky"));
        System.out.println(isExist);

        // reduce - bắt buộc phải chuyển từ đối tượng về danh sách kiểu dữ liệu cơ bản (int, String,...)
        // - sau đó thì mới sử dụng được reduce để làm hàm tích lũy
        int totalAge = animals.stream()
                .map(s -> s.getAge())
                .reduce(0,(total,curr) -> {
                    System.out.println("curr = "+curr);
                    System.out.println("total = "+total);
                    return total + curr;
                });
        System.out.println(totalAge);



    }
}
