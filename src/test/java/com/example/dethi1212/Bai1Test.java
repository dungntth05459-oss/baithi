package com.example.dethi1212;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Bai1Test {
    Bai1 bai1;
    @BeforeEach
    public void setUp() {
        bai1 = new Bai1();
    }
    @Test
    public void testHL_solamin(){
        assertTrue(bai1.kiemtrasonguyenduong(1));
    }
    @Test
    public void testHL_solamax(){
        assertTrue(bai1.kiemtrasonguyenduong(100));
    }
    @Test
    public void testHL_sola45(){
        assertTrue(bai1.kiemtrasonguyenduong(45));
    }
    @Test
    public void testKHL_sobehonmin(){
        assertThrows(IllegalArgumentException.class, ()->{bai1.kiemtrasonguyenduong(-1);});
    }
    @Test
    public void testKHL_solonhonmax(){
        assertThrows(IllegalArgumentException.class, ()->{bai1.kiemtrasonguyenduong(105);});
    }
}