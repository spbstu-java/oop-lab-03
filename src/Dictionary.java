package lab03.src;
import java.io.*;
import java.util.*;

public class Dictionary {
    private final Map<String, String> entries = new LinkedHashMap<>();

    public void loadFromFile(String filePath) throws InvalidFileFormatException, FileReadException {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            int lineNum = 0;
            while ((line = reader.readLine()) != null) {
                lineNum++;
                if (line.isBlank()) continue;

                String[] parts = line.split("\\|", 2);
                if (parts.length != 2) {
                    throw new InvalidFileFormatException(
                        "Неверный формат строки " + lineNum + ": '" + line + "'. Ожидается: слово|перевод");
                }

                String key = parts[0].trim().toLowerCase();
                String value = parts[1].trim();

                if (key.isEmpty() || value.isEmpty()) {
                    throw new InvalidFileFormatException("Пустой ключ или значение в строке " + lineNum);
                }

                entries.put(key, value);
            }
        } catch (FileNotFoundException e) {
            throw new FileReadException("Файл не найден: " + filePath, e);
        } catch (IOException e) {
            throw new FileReadException("Ошибка чтения файла: " + e.getMessage(), e);
        }
    }

    public Map<String, String> getEntries() {
        return Collections.unmodifiableMap(entries);
    }
}