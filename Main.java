package com.vsi.javacore.buoi1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Điểm khởi chạy chương trình, minh họa xử lý dữ liệu mẫu và chạy các ca kiểm thử tự động.
 */
public class Main {

    /**
     * Phương thức khởi chạy chính của chương trình.
     *
     * @param args Tham số dòng lệnh (không sử dụng).
     */
    public static void main(String[] args) {
        try {
            List<String> sampleInputs = buildSampleInputs();
            List<String> maskedOutputs = EmailMasker.maskEmails(sampleInputs);

            System.out.println("=== KET QUA XU LY DU LIEU MAU ===");
            for (String item : maskedOutputs) {
                System.out.println(item);
            }

            runSelfTests();
        } catch (IllegalArgumentException ex) {
            System.err.println("Loi tham so dau vao khong hop le: " + ex.getMessage());
        } catch (Exception ex) {
            System.err.println("Loi khong mong muon trong qua trinh chay chuong trinh: " + ex.getMessage());
        }
    }

    /**
     * Khởi tạo danh sách {@link ArrayList} chứa các chuỗi mẫu theo đề bài.
     *
     * @return Danh sách {@link ArrayList} gồm các chuỗi đầu vào mẫu.
     */
    private static List<String> buildSampleInputs() {
        return new ArrayList<>(Arrays.asList(
                "Java",
                "JavaCore",
                "List",
                "ArrayList",
                "tran.the.dung@vsi-international.com",
                "dungtt@gmail.com",
                "d@ung@vsi-international.com",
                "VietSoftw@re@vsi-international.com",
                "@@@gmail.com"
        ));
    }

    /**
     * Chạy các ca kiểm thử tự động cho {@link EmailMasker}.
     */
    private static void runSelfTests() {
        System.out.println("\n=== KIEM THU TU DONG ===");

        // Test 1: Danh sach mau theo de bai
        List<String> expectedSample = Arrays.asList(
                "tran.the.dung@...",
                "dungtt@...",
                "dung@...",
                "VietSoftwre@...",
                "@..."
        );
        assertEquals("Test 1 - Du lieu mau", expectedSample, EmailMasker.maskEmails(buildSampleInputs()));

        // Test 2: Danh sach rong
        assertEquals("Test 2 - Danh sach rong", Collections.emptyList(),
                EmailMasker.maskEmails(Collections.emptyList()));

        // Test 3: Phan tu null va chuoi ket thuc bang '@'
        List<String> edgeInputs = Arrays.asList(null, "abc@", "no-at-sign");
        assertEquals("Test 3 - Phan tu null & cuoi chuoi '@'", Collections.singletonList("abc@..."),
                EmailMasker.maskEmails(edgeInputs));

        // Test 4: Dau vao null phai nem IllegalArgumentException
        boolean threwExpectedException = false;
        try {
            EmailMasker.maskEmails(null);
        } catch (IllegalArgumentException ex) {
            threwExpectedException = true;
        }
        assertEquals("Test 4 - Nem IllegalArgumentException khi list null", true, threwExpectedException);
    }

    /**
     * So sánh giá trị kỳ vọng và giá trị thực tế, ném {@link AssertionError} nếu sai lệch.
     *
     * @param testName Tên ca kiểm thử.
     * @param expected Giá trị kỳ vọng.
     * @param actual   Giá trị thực tế.
     */
    private static void assertEquals(String testName, Object expected, Object actual) {
        if (!Objects.equals(expected, actual)) {
            throw new AssertionError(testName + " FAILED. Expected: " + expected + ", Actual: " + actual);
        }
        System.out.println(testName + " -> PASS");
    }
}
