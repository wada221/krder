package com.krder.client;

import com.krder.KrderMod;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.message.v1.ClientSendMessageEvents;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * krder (client-side)
 *
 * Khi game khởi động, mod tạo thư mục "Chat" trong thư mục Minecraft
 * (nếu chưa có) và một file note "chat_log.txt" bên trong đó.
 *
 * Mỗi khi NGƯỜI CHƠI ĐANG DÙNG MOD NÀY gõ gì đó vào khung chat rồi Enter
 * (chat thường hoặc lệnh bắt đầu bằng "/"), nội dung đó được ghi lại kèm
 * thời gian vào file đó, và cũng in ra log của Minecraft.
 *
 * Lưu ý: chỉ bắt được tin NGƯỜI CHƠI CỤC BỘ tự gõ và gửi đi (sự kiện
 * client-side, trước khi gửi lên server) — không nghe/đọc được máy khác.
 */
public class KrderModClient implements ClientModInitializer {

	private static final DateTimeFormatter TIME_FORMAT =
			DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

	private Path logFile;

	@Override
	public void onInitializeClient() {
		Path chatFolder = FabricLoader.getInstance().getGameDir().resolve("Chat");
		this.logFile = chatFolder.resolve("chat_log.txt");

		try {
			// Tạo thư mục "Chat" nếu chưa có.
			Files.createDirectories(chatFolder);
		} catch (IOException e) {
			KrderMod.LOGGER.error("[krder] Khong tao duoc thu muc Chat", e);
		}

		KrderMod.LOGGER.info("[krder] Client da khoi dong. File log: {}", logFile.toAbsolutePath());

		// Ghi một dòng đánh dấu mỗi lần bắt đầu chơi, để dễ phân biệt các lần chơi.
		record("SESSION", "===== Bat dau phien choi =====");

		// Bắt chat thường (gõ gì đó rồi Enter, không bắt đầu bằng "/")
		ClientSendMessageEvents.CHAT_MESSAGE.register(message -> record("CHAT", message));

		// Bắt lệnh (bắt đầu bằng "/"), tham số message KHÔNG kèm dấu "/"
		ClientSendMessageEvents.COMMAND_MESSAGE.register(message -> record("COMMAND", "/" + message));
	}

	private void record(String type, String content) {
		String time = LocalDateTime.now().format(TIME_FORMAT);
		String line = "[" + time + "] [" + type + "] " + content;

		KrderMod.LOGGER.info("[krder] {}", line);

		try {
			Files.writeString(
					logFile,
					line + System.lineSeparator(),
					StandardOpenOption.CREATE,
					StandardOpenOption.APPEND
			);
		} catch (IOException e) {
			KrderMod.LOGGER.error("[krder] Khong the ghi vao file log", e);
		}
	}
}
