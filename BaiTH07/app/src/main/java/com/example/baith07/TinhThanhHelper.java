package com.example.baith07;

import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/**
 * Cung cấp danh sách 34 đơn vị hành chính cấp tỉnh hiện tại của Việt Nam
 * (theo Nghị quyết 202/2025/QH15) và hỗ trợ tìm kiếm không phân biệt dấu.
 */
public final class TinhThanhHelper {

    private static final Pattern COMBINING_MARKS = Pattern.compile("\\p{InCombiningDiacriticalMarks}+");

    private static final List<String> DANH_SACH_TINH_THANH = Arrays.asList(
            // 6 thành phố trực thuộc Trung ương
            "Thành phố Hà Nội",
            "Thành phố Hồ Chí Minh",
            "Thành phố Hải Phòng",
            "Thành phố Đà Nẵng",
            "Thành phố Cần Thơ",
            "Thành phố Huế",
            // 28 tỉnh
            "Tỉnh An Giang",
            "Tỉnh Bắc Ninh",
            "Tỉnh Cà Mau",
            "Tỉnh Cao Bằng",
            "Tỉnh Đắk Lắk",
            "Tỉnh Điện Biên",
            "Tỉnh Đồng Nai",
            "Tỉnh Đồng Tháp",
            "Tỉnh Gia Lai",
            "Tỉnh Hà Tĩnh",
            "Tỉnh Hưng Yên",
            "Tỉnh Khánh Hòa",
            "Tỉnh Lai Châu",
            "Tỉnh Lâm Đồng",
            "Tỉnh Lạng Sơn",
            "Tỉnh Lào Cai",
            "Tỉnh Nghệ An",
            "Tỉnh Ninh Bình",
            "Tỉnh Phú Thọ",
            "Tỉnh Quảng Ngãi",
            "Tỉnh Quảng Ninh",
            "Tỉnh Quảng Trị",
            "Tỉnh Sơn La",
            "Tỉnh Tây Ninh",
            "Tỉnh Thái Nguyên",
            "Tỉnh Thanh Hóa",
            "Tỉnh Tuyên Quang",
            "Tỉnh Vĩnh Long"
    );

    private TinhThanhHelper() {
    }

    public static ArrayList<String> getDanhSachTinhThanh() {
        return new ArrayList<>(DANH_SACH_TINH_THANH);
    }

    public static List<String> filterTinhThanh(List<String> source, String query) {
        if (query == null || query.trim().isEmpty()) {
            return new ArrayList<>(source);
        }
        String normalizedQuery = normalizeVietnamese(query);
        List<String> result = new ArrayList<>();
        for (String item : source) {
            if (normalizeVietnamese(item).contains(normalizedQuery)) {
                result.add(item);
            }
        }
        return result;
    }

    static String normalizeVietnamese(String input) {
        if (input == null) {
            return "";
        }
        String trimmed = input.trim().toLowerCase(Locale.ROOT);
        String decomposed = Normalizer.normalize(trimmed, Normalizer.Form.NFD);
        return COMBINING_MARKS.matcher(decomposed)
                .replaceAll("")
                .replace('đ', 'd');
    }
}
