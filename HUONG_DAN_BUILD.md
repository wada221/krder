# Cách build mod krder (Minecraft 1.21.11, Fabric) thành .jar

Thư mục này đã đầy đủ `gradlew`, `gradlew.bat`, `gradle/` — không cần tải
thêm gì thêm ngoài những gì Gradle tự tải khi build.

## Yêu cầu
- **JDK 21** (bắt buộc cho MC 1.21.11). Tải tại https://adoptium.net (chọn bản 21, "Temurin").
- Có mạng Internet bình thường (để Gradle tải Minecraft/Fabric lần đầu — máy
  mình dùng để soạn code này bị chặn mạng nên không tự build hộ được).

## Các bước

1. Giải nén thư mục này ra máy, ví dụ Desktop.
2. Mở terminal/cmd ngay tại thư mục đó (thư mục có file `build.gradle`).
3. Chạy:
   - Windows: `gradlew.bat build`
   - macOS/Linux: `./gradlew build`
4. Lần đầu sẽ mất vài phút vì Gradle tải bộ Gradle 9.8.2, Minecraft 1.21.11,
   Fabric Loader, Fabric API... Cứ để nó chạy, đừng tắt.
5. Build xong (không có dòng `FAILURE` màu đỏ), file `.jar` nằm ở:
   `build/libs/krder-1.0.0.jar`
6. Cài vào Minecraft:
   - Cài Fabric Loader cho Minecraft **1.21.11**.
   - Tải **Fabric API** đúng bản 1.21.11 tại https://modrinth.com/mod/fabric-api
   - Bỏ cả `krder-1.0.0.jar` và file Fabric API vừa tải vào thư mục `mods`.

## Mod làm gì

- Khi mở game, mod tự tạo thư mục **Chat** trong thư mục Minecraft (nếu chưa
  có), bên trong có file note **chat_log.txt**.
- Mỗi khi bạn gõ gì đó vào khung chat trong game rồi Enter (kể cả lệnh `/...`),
  mod ghi lại dòng đó kèm giờ vào file đó.
- Đồng thời in ra log Minecraft (`logs/latest.log`) để dễ kiểm tra.
- Chỉ ghi lại tin do **chính người chơi đang chạy mod** gõ và gửi đi — không
  đọc được màn hình hay chat của người chơi khác.

## Nếu build lỗi

Copy nguyên đoạn lỗi màu đỏ cuối cùng trong terminal gửi lại, mình sẽ xem và
sửa code giúp.
