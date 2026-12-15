package demo_lambda_expression;

public class Main {
    public static void main(String[] args) {
        // Lambda Expression là triển khai functional interface nhanh

        // Nếu như không có lambda thì phải tạo 1 lớp con và triển khai logic

        // Lambda sẽ giải quyết điều đó
        // Gần như lambda có 1 tham số sẽ chuyển đổi được về method references
        // Method References chỉ là rút lại của lambda không phải thay thế
        Calculate handleAdd = System.out::println;
        handleAdd.print(1);
    }
}
