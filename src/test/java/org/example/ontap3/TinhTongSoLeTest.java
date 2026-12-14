package org.example.ontap3;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TinhTongSoLeTest {
    private TinhTongSoLe TTSL;

    @BeforeEach
    void setUp(){
        TTSL = new TinhTongSoLe();
    }

    //HL: 1,2,499,500
    //KHL: 0,501
    @Test
    public void HL_bien1(){
        int thucTe = TTSL.tinhTong(1, 500);
        int mongMuon = 62500;
        assertEquals(mongMuon, thucTe);
    }

    @Test
    public void HL_bien2(){
        int thucTe = TTSL.tinhTong(2, 500);
        int mongMuon = 62499;
        assertEquals(mongMuon, thucTe);
    }

    @Test
    public void HL_bien499(){
        int thucTe = TTSL.tinhTong(499, 500);
        int mongMuon = 499;
        assertEquals(mongMuon, thucTe);
    }

    @Test
    public void HL_bien500(){
        int thucTe = TTSL.tinhTong(500, 500);
        int mongMuon = 0;
        assertEquals(mongMuon, thucTe);
    }

    @Test
    public void KHL_bien0(){
        assertThrows(IllegalArgumentException.class, () -> TTSL.tinhTong(0, 500));
    }

    @Test
    public void KHL_bien501(){
        assertThrows(IllegalArgumentException.class, () -> TTSL.tinhTong(501, 500));
    }
}