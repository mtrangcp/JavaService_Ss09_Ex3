- Tránh lãng phí bộ nhớ do khởi tạo chuỗi vô điều kiện:** Khi dùng dấu cộng chuỗi (`"A" + id`), 
Java sẽ luôn thực hiện phép cộng chuỗi và tạo ra một đối tượng String mới trong bộ nhớ Heap, 
bất kể log level đó có đang được bật hay không (ví dụ: log level cấu hình là INFO, nhưng code vẫn chạy 
phép cộng chuỗi cho log DEBUG).
- Cơ chế Lazy Evaluation của Parameterized `{}`:** Với `{}`, SLF4J chỉ truyền các tham số dưới dạng 
mảng đối tượng. Phép nối chuỗi thực sự chỉ diễn ra **SAU KHI** hệ thống kiểm tra và xác nhận Log Level 
đó được phép ghi (ví dụ: chỉ khi cấu hình cho phép ghi INFO thì nó mới xử lý chuỗi). Nếu log level bị tắt, 
tham số sẽ bị bỏ qua, tiết kiệm tối đa CPU và bộ nhớ (Garbage Collection không phải dọn rác).
- Tự động hóa với `@Slf4j`:** Giúp loại bỏ hoàn toàn lỗi "râu ông nọ cắm cằm bà kia" do copy-paste dòng 
khởi tạo Logger từ class này sang class khác (ví dụ: Khai báo ở `InventoryService` nhưng copy nhầm 
`LoggerFactory.getLogger(UserService.class)`).