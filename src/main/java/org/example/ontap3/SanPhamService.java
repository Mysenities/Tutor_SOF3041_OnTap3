package org.example.ontap3;

import java.util.ArrayList;
import java.util.List;

public class SanPhamService {
    private List<SanPham>  sanPhamList = new ArrayList<>();

    public boolean themSp(SanPham sp) {
        // Kiểm tra đối tượng SanPham nó null ko
        if (sp == null) {
            throw new IllegalArgumentException("Khong duoc de trong");
        }
        if(sp.getMa() == null || sp.getMa().trim().isEmpty()) {
            throw new IllegalArgumentException("ma SP Khong duoc de trong");
        }
        //Kiem tra so luong <200
        if(sp.getSoLuong() < 1 || sp.getSoLuong() > 200) {
            throw new IllegalArgumentException("so luong khong hop le");
        }

        //validate ma ton tai 1 diem trong de
        for(SanPham sp1 : sanPhamList) {
            if(sp1.getMa().equals(sp.getMa())) {
                throw new IllegalArgumentException("ma SP Kbi trung, vui long nhap lai");
            }
        }
        sanPhamList.add(sp);
        return true;
    }
}
