Phần 1 - Báo cáo phân tích (I/O) và Thiết kế giải pháp:
Xác định công cụ cần dùng (Cookie hay Session?). Giải thích tại sao không dùng cái còn lại.
Làm thế nào để chặn bẫy dữ liệu XSS do Hacker nhòm ngó thông qua JavaScript?


---
- Công cụ cần dùng: Cookie
- Lý do không dùng Session: Do khi đóng trình duyệt là session sẽ bị xóa ngay lập tức
- Lý do dùng cookie: lưu xuống máy khách, nhớ 30 ngày được nếu set up
- Chặn bẫy dữ liệu XSS: setHttpOnly = true -> chỉ cho phép thay đổi qua http, js bị block