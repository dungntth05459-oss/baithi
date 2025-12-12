package com.example.dethi1212;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SachServiceTest {
    SachService sach;
    @BeforeEach
    public void setUp() {
        sach = new SachService();
    }
    @Test
    public void themHL(){
        Sach sc = new Sach("01","abc","john doe",1992,100);
        assertTrue(sach.themSach(sc));
    }
    @Test
    public void themKHL_namthaphon1990(){
        Sach sc = new Sach("01","abc","john doe",1989,100);
        assertThrows(IllegalArgumentException.class, () -> sach.themSach(sc));
    }
    @Test
    public void themKHL_namcaohon2025(){
        Sach sc = new Sach("01","abc","john doe",2029,100);
        assertThrows(IllegalArgumentException.class, () -> sach.themSach(sc));
    }
    @Test
    public void themKHL_tentrong(){
        Sach sc = new Sach("01","","john doe",1989,100);
        assertThrows(IllegalArgumentException.class, () -> sach.themSach(sc));
    }
    @Test
    public void suaHL_thaytensach(){
        Sach sc = new Sach("01","abc","john doe",1992,100);
        assertTrue(sach.themSach(sc));
        assertTrue(sach.suaSach("01","abcd","john doe",1995,200));
    }
    @Test
    public void suaHL_thaytensachvanam(){
        Sach sc = new Sach("01","abc","john doe",1992,100);
        assertTrue(sach.themSach(sc));
        assertTrue(sach.suaSach("01","abcd","john doe",2025, 900.4F));
    }
    @Test
    public void suaHL_thaytentacgia(){
        Sach sc = new Sach("01","abc","john doe",1992,100);
        assertTrue(sach.themSach(sc));
        assertTrue(sach.suaSach("01","abcde","john doed",2023, 100.4F));
    }
    @Test
    public void suaKHL_tentrong(){
        Sach sc = new Sach("01","abc","john doe",1992,100);
        assertTrue(sach.themSach(sc));
        assertThrows(IllegalArgumentException.class,() -> sach.suaSach("01","","john doed",2029, 100.4F));
    }
    @Test
    public void suaKHL_namthaphon1990(){
        Sach sc = new Sach("01","abc","john doe",1992,100);
        assertTrue(sach.themSach(sc));
        assertThrows(IllegalArgumentException.class, () -> sach.suaSach("01","abcde","john doed",1989, 100.4F));
    }
    @Test
    public void suaKHL_namcaohon2025(){
        Sach sc = new Sach("01","abc","john doe",1992,100);
        assertTrue(sach.themSach(sc));
        assertThrows(IllegalArgumentException.class,() -> sach.suaSach("01","abcde","john doed",2029, 100.4F));
    }
}