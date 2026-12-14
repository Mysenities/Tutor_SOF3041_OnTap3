package org.example.ontap3;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SanPhamServiceTest {
    private SanPhamService sanPhamService;

    @BeforeEach
    void setUp() {
        sanPhamService = new SanPhamService();
    }


    //Test thoiLuong
    //Thoi luong = 1,2,199,200 HL
    // KHL = 0,201
    @Test
    public void HL_bien1() {
        SanPham sp = new SanPham("SP001", "Joker", 2000, 1, "Banh");
        assertTrue(sanPhamService.themSp(sp));
    }

    @Test
    public void HL_bien2() {
        SanPham sp = new SanPham("SP001", "Joker", 2000, 2, "Banh");
        assertTrue(sanPhamService.themSp(sp));
    }

    @Test
    public void HL_bien199() {
        SanPham sp = new SanPham("SP001", "Joker", 2000, 199, "Banh");
        assertTrue(sanPhamService.themSp(sp));
    }

    @Test
    public void HL_bien200() {
        SanPham sp = new SanPham("SP001", "Joker", 2000, 200, "Banh");
        assertTrue(sanPhamService.themSp(sp));
    }

    @Test
    public void KHL_bien0() {
        SanPham sp = new SanPham("SP001", "Joker", 2000, 0, "Banh");
        assertThrows(IllegalArgumentException.class, () -> sanPhamService.themSp(sp));
    }

    @Test
    public void KHL_bien201() {
        SanPham sp = new SanPham("SP001", "Joker", 2000, 201, "Banh");
        assertThrows(IllegalArgumentException.class, () -> sanPhamService.themSp(sp));
    }

    //Validate ma ton tai
    @Test
    public void KHL_maTonTai() {
        SanPham sp1 = new SanPham("SP001", "Joker", 2000, 199, "Banh");
        sanPhamService.themSp(sp1);
        SanPham sp2 = new SanPham("SP001", "Joker1", 2001, 199, "Banh");
        assertThrows(IllegalArgumentException.class, () -> sanPhamService.themSp(sp2));
    }
}