package demo_collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class DemoLoop {
    public static void main(String[] args) {

        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(3);
//        for (int i = 0; i < list.size(); i++) {
//            if(list.get(i) == 3) {
//                list.remove(i);
//            }
//        }

//        System.out.println(list);

        // rất nhiều người hay sử dụng để xóa phàn tử trong mảng
        // duyệt và tìm index muốn xóa
        // ra ngoài vòng lặp mới thực hiện xóa theo index

        // Iterator - có thể xóa trong vòng lặp được
//        Iterator<Integer> integer = list.iterator();
//        while (integer.hasNext()) {
//            if(integer.next().equals(3)) {
//                integer.remove();
//            }
//        }
//
//        System.out.println(list);

        // ListIterator - tương đói giống với Iterator - nó có thể thêm sửa xóa trong vòng lặp được
        // Chỉ sử dụng được những danh sách thuộc tập list thôi là arrayList và linkedList
        ListIterator<Integer> listIterator = list.listIterator();
        while (listIterator.hasNext()) {
            if(listIterator.next().equals(2)) {
                listIterator.add(10);
            }
        }
        System.out.println(list);
    }
}
