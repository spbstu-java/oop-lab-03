import exceptions.*;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

public class Dictionary {

    private final Map<String, String> words = new LinkedHashMap<>();

    private Dictionary() {
    }

    public static Dictionary load(Path path)
            throws FileReadException, InvalidFileFormatException {
        Dictionary dictionary = new Dictionary();
        try (BufferedReader reader = Files.newBufferedReader(
                path, StandardCharsets.UTF_8)) {

            String line;
            int lineNumber = 0;

            while ((line = reader.readLine()) != null) {
                lineNumber++;

                if (line.isBlank()) {
                    continue;
                }

                String[] parts = line.split("\\|", -1);

                if (parts.length != 2) {
                    throw new InvalidFileFormatException(
                            "Err in str " + lineNumber +
                                    ": expected format «word | translate»"
                    );
                }

                String word = parts[0].trim();
                String translation = parts[1].trim();

                if (word.isEmpty() || translation.isEmpty()) {
                    throw new InvalidFileFormatException(
                            "Err in str " + lineNumber +
                                    ": word or translate doesn't exist"
                    );
                }

                String key = word.toLowerCase(java.util.Locale.ROOT)
                        .replaceAll("\\s+", " ");

                dictionary.words.put(key, translation);
            }

        } catch (IOException | SecurityException e) {
            throw new FileReadException(
                    "Cannot read file " + path, e
            );
        }

        return dictionary;
    }

    public Map<String, String> getWords() {
        return Map.copyOf(words);
    }
}