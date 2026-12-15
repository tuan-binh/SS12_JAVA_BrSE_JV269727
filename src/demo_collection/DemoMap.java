package demo_collection;

import java.util.*;

public class DemoMap {
    public static void main(String[] args) {
        // Cách nó lưu trữ
//        Map<String, String> dictionary = new HashMap<>();
//        dictionary.put("a","Hello");
//        dictionary.put("b","World");
//        System.out.println(dictionary);
//        Set<String> key = dictionary.keySet();
//        System.out.println(key);
//        Collection<String> values = dictionary.values();
//        System.out.println(values);

        // Đếm số lượng phần tử trong chuỗi
        // VD: hello world -> h:1, e:1, l:3, o:2 _:1, w:1,o:2,r:1,l:3, d:1
//        String str = "hello world";
//        Map<Character, Integer> map = new HashMap<>();
//        for (int i = 0; i < str.length(); i++) {
//            map.put(str.charAt(i),0);
//        }
//
//        for (Map.Entry<Character,Integer> entry : map.entrySet()) {
//            for (int i = 0; i < str.length(); i++) {
//                if(entry.getKey().equals(str.charAt(i))) {
//                    entry.setValue( entry.getValue() + 1 );
//                }
//            }
//        }
//
//        System.out.println(map);

        // Bài toán nâng cao
        Map<String,String> map = new TreeMap<>();
        map.put(null,null);
        // null có sắp xếp được không? không sắp xếp được
        System.out.println(map);


    }
}
