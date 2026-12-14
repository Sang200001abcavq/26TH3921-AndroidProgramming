package com.example.baith07;

import org.junit.Test;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class TinhThanhHelperTest {

    @Test
    public void danhSachTinhThanh_has34DistinctEntries() {
        List<String> provinces = TinhThanhHelper.getDanhSachTinhThanh();
        Set<String> unique = new HashSet<>(provinces);

        assertEquals(34, provinces.size());
        assertEquals(34, unique.size());
        assertTrue(provinces.contains("Thành phố Hà Nội"));
        assertTrue(provinces.contains("Thành phố Hồ Chí Minh"));
        assertTrue(provinces.contains("Thành phố Huế"));
        assertTrue(provinces.contains("Tỉnh Đồng Nai"));
        assertTrue(provinces.contains("Tỉnh Khánh Hòa"));
        assertTrue(provinces.contains("Tỉnh Lâm Đồng"));
        assertTrue(provinces.contains("Tỉnh Cà Mau"));
    }

    @Test
    public void filterTinhThanh_supportsAccentedAndUnaccentedQueries() {
        List<String> source = TinhThanhHelper.getDanhSachTinhThanh();

        List<String> hanoi = TinhThanhHelper.filterTinhThanh(source, "ha noi");
        assertEquals(1, hanoi.size());
        assertEquals("Thành phố Hà Nội", hanoi.get(0));

        List<String> dakLak = TinhThanhHelper.filterTinhThanh(source, "dak lak");
        assertEquals(1, dakLak.size());
        assertEquals("Tỉnh Đắk Lắk", dakLak.get(0));

        List<String> dong = TinhThanhHelper.filterTinhThanh(source, "Đồng");
        assertEquals(3, dong.size());
        assertTrue(dong.contains("Tỉnh Đồng Nai"));
        assertTrue(dong.contains("Tỉnh Đồng Tháp"));
        assertTrue(dong.contains("Tỉnh Lâm Đồng"));
    }

    @Test
    public void filterTinhThanh_handlesBlankAndNoMatch() {
        List<String> source = TinhThanhHelper.getDanhSachTinhThanh();

        assertEquals(34, TinhThanhHelper.filterTinhThanh(source, "").size());
        assertEquals(34, TinhThanhHelper.filterTinhThanh(source, "   ").size());
        assertEquals(34, TinhThanhHelper.filterTinhThanh(source, null).size());
        assertTrue(TinhThanhHelper.filterTinhThanh(source, "xyz123").isEmpty());
    }
}
