# Phân tích: Bảo mật động bằng Custom Annotation

**1. Định nghĩa Input / Output của luồng xử lý AOP:**
* **Input:** Lời gọi hàm đến các phương thức giao dịch (`withdraw`, `transfer`) kèm theo danh sách tham số (bao gồm cả mã OTP).
* **Output:** * Cho phép phương thức gốc tiếp tục chạy nếu OTP hợp lệ.
    * Ném ra ngoại lệ (Exception) làm gián đoạn luồng chạy nếu OTP rỗng, null, hoặc sai.

**2. Tại sao Custom Annotation tối ưu hơn Pointcut quét theo tên hàm?**
* **Tính rõ ràng (Explicit Intent):** Nhìn vào phương thức có gắn `@RequiresOTP`, bất kỳ lập trình viên nào cũng ngay lập tức hiểu phương thức này cần xác thực bảo mật. Quét theo tên (`execution(* *.*.transfer(..))`) là một "ma thuật ngầm" (implicit), người đọc code gốc không thể biết hàm này đang bị can thiệp bởi AOP.
* **Tính linh hoạt & An toàn khi Refactor:** Nếu dùng quy tắc tên hàm (ví dụ: quét tất cả hàm bắt đầu bằng `add*` hay `transfer*`), khi đổi tên hàm hoặc thêm một hàm mới có tên tương tự nhưng không cần bảo mật, hệ thống sẽ chạy sai logic. Với Annotation, bạn có toàn quyền kiểm soát: muốn bảo mật hàm nào thì chỉ việc gắn tag vào hàm đó, tên hàm là gì không còn quan trọng.