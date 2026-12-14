package org.example.ontap3;

public class TinhTongSoLe {
    public int tinhTong(int a, int b) {
        //Kiểm tra điểm bắt đầu và kết thúc
        if (a < 1 || a > 500 || b > 500) {
            throw new IllegalArgumentException("Khoang hop lẹ la 1 den 500");
        }
        int tong = 0;
        for (int i = a; i <= b; i++) {
            if(i % 2 != 0) {
                tong += i;
            }
        }
        return tong;
    }
}
