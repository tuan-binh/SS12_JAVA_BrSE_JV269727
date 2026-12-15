package demo_exception;

import demo_exception.utils.InputUtils;

import java.io.File;
import java.io.FileReader;
import java.util.Scanner;

public class DemoException {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Checked Exception
//        System.out.println("Nhập số chia: ");
//        int input = sc.nextInt();
//         File file = new FileReader("D://");
//
//        // Unchecked Exception
//
//        // Xử lý try catch là xử lý tại chỗ
//        try {
//            // khối try là khối chưa code có thể xảy ra ngoại lệ
//            int result = 10/input;
//            System.out.println(result);
//        } catch (ArithmeticException e) {
//            // Khối bắt lỗi
//            System.err.println("Không thể chia cho 0");
//        } finally {
//            // nơi dọn dẹp tài nguyên
//            sc.close();
//        }
//        System.out.println("Chương trình đang chạy");

        // Nơi nào gọi nó thì đều phải xử lý hoặc là ném tiếp
//        try {
//            int value = handleInputInteger(sc);
//            System.out.println(value);
//        } catch (NumberFormatException e) {
//            System.err.println("Vui lòng nhập đúng định dạng");
//        }
        System.out.println("Nhập vào số nguyên bất kỳ: ");
        int value = InputUtils.getInteger(sc);
        double valueDouble = InputUtils.getDouble(sc);
        System.out.println(value);


    }

    public static int handleInputInteger(Scanner sc) throws NumberFormatException {
        // Hiện tại nơi này đang ko chịu trách nghiệm xử lý lỗi
        System.out.println("Nhập giá trị: ");
        return Integer.parseInt(sc.nextLine());
    }

    // nhập số nguyên nhập sai yêu cầu nhập lại


    // mở rộng các bài toán sau này: chúng ta có thể tạo ra 1 lớp riêng chuyên để nhập:
//    getInteger
//    getFloat
//    getDouble
}
