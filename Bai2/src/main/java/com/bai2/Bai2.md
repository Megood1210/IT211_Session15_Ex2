Sự khác biệt cơ bản giữa cơ chế bảo vệ CSRF dành cho ứng dụng web truyền thống 
(session-based) và ứng dụng REST API (stateless/token-based):
| Tiêu chí        | Web truyền thống (Session-based)   | REST API (Stateless/Token-based)        |
| --------------- | ---------------------------------- | --------------------------------------- |
| Cơ chế xác thực | Session + Cookie                   | JWT/Token trong Header                  |
| Lưu trạng thái  | Có session trên server             | Không lưu trạng thái (stateless)        |
| CSRF xảy ra khi | Browser tự gửi cookie theo request | Token thường được gửi thủ công trong    |
|                 |                                    |Authorization Header                     |
| Cách bảo vệ     | CSRF Token trong form              | Có thể tắt CSRF hoặc dùng token strategy|

Việc vô hiệu hóa CSRF một cách mù quáng (ví dụ: áp dụng cho cả ứng dụng web truyền thống) có thể dẫn 
đến những lỗ hổng bảo mật nghiêm trọng vì
-Browser tự gửi cookie session của nạn nhân.
-Request được xem là hợp lệ.
-Tiền có thể bị chuyển trái phép.