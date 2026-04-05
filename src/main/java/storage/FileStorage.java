package storage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Collections;
import java.util.List;

public class FileStorage implements Storage {

    private final Path baseDirectory;

    public FileStorage(String baseDirectory) {
        this.baseDirectory = Path.of(baseDirectory);
        initializeBaseDirectory();
    }

    private void initializeBaseDirectory() {
        try {
            Files.createDirectories(baseDirectory);
        } catch (IOException e) {
            throw new RuntimeException("스토리지 기본 디렉토리 생성 실패: " + baseDirectory, e);
        }
    }

    @Override
    public void write(String table, String row) {
        validateTableName(table);
        validateRow(row);

        Path tableFile = resolveTableFile(table);

        try {
            Files.writeString(
                    tableFile,
                    row + System.lineSeparator(),
                    StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );
        } catch (IOException e) {
            throw new RuntimeException("데이터 쓰기 실패. table=" + table, e);
        }
    }

    @Override
    public List<String> readAll(String table) {
        validateTableName(table);

        Path tableFile = resolveTableFile(table);

        if (!Files.exists(tableFile)) {
            return Collections.emptyList();
        }

        try {
            return Files.readAllLines(tableFile, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException("데이터 읽기 실패. table=" + table, e);
        }
    }

    private void validateTableName(String table) {
        if (table == null || table.isBlank()) {
            throw new IllegalArgumentException("table 이름은 비어 있을 수 없습니다.");
        }
    }

    private void validateRow(String row) {
        if (row == null || row.isBlank()) {
            throw new IllegalArgumentException("row 데이터는 비어 있을 수 없습니다.");
        }
    }

    private Path resolveTableFile(String table) {
        return baseDirectory.resolve(table + ".db");
    }
}
