package demo_generic;

public class Main {
    public static void main(String[] args) {
        // Wrapper Class
        // Các kiểu dữ liệu nguyên thủy --> đối tượng
        /*
            byte --> Byte
            short --> Short
            int  --> Integer
            long --> Long
            double --> Double
            float --> Float
            boolean --> Boolean
            char --> Charactor
        */

        Person<String> person = new Person<>();
        person.setPhone("12378012");

        Person<Integer> personInt = new Person<>();
        personInt.setPhone(123);

        String[] phones = {"Apple","Samsung","Huawei"};
        Float[] scores = {7.5F, 3.4F, 2.5F};
        printArray(phones);
        printArray(scores);
    }

    public static <T> void printArray(T[] array) {
        // for( Datatype variable : arrayName ) {
        //      ...
        // } - foreach
        for (T t : array) {
            System.out.println(t);
        }
    }

}
