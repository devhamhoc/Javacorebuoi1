package com.vsi.javacore.buoi1;

import java.util.ArrayList;
import java.util.List;

/**
 * Lớp tiện ích xử lý lọc và che các chuỗi chứa ký tự {@code @}
 * theo hướng tối ưu bộ nhớ (không dùng đệ quy và không dùng regex).
 */
public final class EmailMasker {

    /** Ký tự phân tách cần giữ lại duy nhất ở vị trí cuối cùng. */
    private static final char AT_SYMBOL = '@';

    /** Chuỗi thay thế cho toàn bộ phần ký tự phía sau {@code @} cuối cùng. */
    private static final String MASK_SUFFIX = "...";

    /** Thông điệp lỗi chuẩn khi danh sách đầu vào bị {@code null}. */
    private static final String NULL_INPUT_ERROR_MSG = "Danh sach dau vao khong duoc phep null.";

    /**
     * Ngăn khởi tạo thể hiện (instance) vì lớp chỉ cung cấp phương thức tĩnh.
     */
    private EmailMasker() {
    }

    /**
     * Lọc các phần tử có chứa ký tự {@code @} trong danh sách đầu vào,
     * loại bỏ toàn bộ các ký tự {@code @} đứng trước ký tự {@code @} cuối cùng
     * và thay thế phần đứng sau ký tự {@code @} cuối cùng bằng {@code "..."}.
     *
     * <p>Các phần tử {@code null} hoặc không chứa ký tự {@code @} sẽ được bỏ qua.
     *
     * @param inputs Danh sách chuỗi đầu vào cần xử lý (không được {@code null}).
     * @return Danh sách {@link ArrayList} mới chứa các chuỗi đã được che phần sau {@code @}.
     * @throws IllegalArgumentException Nếu danh sách {@code inputs} là {@code null}.
     */
    public static List<String> maskEmails(List<String> inputs) {
        if (inputs == null) {
            throw new IllegalArgumentException(NULL_INPUT_ERROR_MSG);
        }

        List<String> maskedResults = new ArrayList<>();
        for (int index = 0; index < inputs.size(); index++) {
            String rawEntry = inputs.get(index);
            if (rawEntry == null) {
                continue;
            }

            String maskedEntry = maskSingleEntry(rawEntry);
            if (maskedEntry != null) {
                maskedResults.add(maskedEntry);
            }
        }

        return maskedResults;
    }

    /**
     * Xử lý một chuỗi đơn lẻ: giữ lại duy nhất ký tự {@code @} cuối cùng,
     * loại bỏ các {@code @} phía trước và thay toàn bộ phần sau thành {@code "..."}.
     *
     * @param rawEntry Chuỗi đầu vào khác {@code null}.
     * @return Chuỗi đã chuẩn hóa nếu chứa ít nhất một ký tự {@code @}; ngược lại trả về {@code null}.
     */
    private static String maskSingleEntry(String rawEntry) {
        int lastAtIndex = rawEntry.lastIndexOf(AT_SYMBOL);
        if (lastAtIndex < 0) {
            return null;
        }

        // Cấp phát sẵn dung lượng tối đa để hạn chế cấp phát lại mảng ký tự trên Heap.
        int estimatedCapacity = lastAtIndex + 1 + MASK_SUFFIX.length();
        StringBuilder builder = new StringBuilder(estimatedCapacity);

        for (int i = 0; i < lastAtIndex; i++) {
            char currentChar = rawEntry.charAt(i);
            if (currentChar != AT_SYMBOL) {
                builder.append(currentChar);
            }
        }

        builder.append(AT_SYMBOL).append(MASK_SUFFIX);
        return builder.toString();
    }
}
