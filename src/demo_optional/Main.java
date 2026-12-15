package demo_optional;

import demo_collection.Animal;

import java.util.Optional;

public class Main {
    public static void main(String[] args) {
//        Animal animal = new Animal("Dog",1);
        Animal animal = null;

        // Cách biến đổi về optional
        Optional<Animal> optionalAnimal = Optional.ofNullable(animal);
//        optionalAnimal.isPresent() // trả về true nếu như có giá trị (khác null)

        // KẾT LUẬN: Optional sinh ra là để bắt chúng ta phải xử mọi trường hợp có thể xảy ra là null
        if(optionalAnimal.isPresent()) {
            Animal animal1 = optionalAnimal.get();
            System.out.println(animal1);
        } else {
            System.err.println("Giá trị đang là null không thể thực hiện");
        }

        // Và có mấy cách viết nhanh hơn là
        Animal animal1 = optionalAnimal.orElse(null);
        System.out.println(animal1);
        // orElse(default) - nếu như nó không có giá trị thì sẽ trả về cho giá trị default ở orElse còn nếu có thì sẽ trả về giá trị
        // orElseGet(() -> return giá trị mặc định) -> sử dụng cái supplier - dành cho những bài toán mà cần trả về giá trị mặc định
        // orElseThrow() -> nếu có giá trị thì trả về còn không thì sẽ ném lỗi ra cho bên nào gọi thì phải xử lý lỗi đó
    }
}
