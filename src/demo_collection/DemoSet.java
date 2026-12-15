package demo_collection;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class DemoSet {
    public static void main(String[] args) {
        // Giải quyết về vấn đề trùng lặp
        Set<Integer> set = new HashSet<>();
        set.add(1);
        set.add(2);
        set.add(3);
        set.add(5);
        set.add(5);
        System.out.println(set);
        // {name: husky, age: 5}

        Set<String> names = new LinkedHashSet<>();
        names.add("Nguyễn Văn A");
        names.add("Vương Thị B");
        names.add("Trần Văn C");
        System.out.println(names);
    }
}
