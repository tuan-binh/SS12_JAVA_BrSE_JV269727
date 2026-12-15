package demo_datetime_api;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class Main {
    public static void main(String[] args) {
//        Date date = new Date();
//        // Ngày hiện tại
//        // Muốn sau lấy giá trị sau 4 ngày thì làm nào?
//        Date after = new Date(date.getTime() + (4 * 24 * 60 * 60 * 1000));
        LocalDate localDate = LocalDate.now();
//        System.out.println(localDate);
        LocalDate after = localDate.plusDays(4);

        Period period = Period.between(localDate, after);
        System.out.println(period.getDays());

        // BÀI TOÁN: LÀM SAO NHẬP GIÁ TRỊ CHUỖI --> LOCALDATE ĐƯỢC ĐÂY
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String date = "12/12/2026";

        LocalDate time = LocalDate.parse(date,dtf);
        System.out.println(time);

    }
}
