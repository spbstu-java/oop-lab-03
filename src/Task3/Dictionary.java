package Task3;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class Dictionary {

    private final Map<String, String> entries = new LinkedHashMap<>();

    private List<String> keysByLength = List.of();

    public void load(String filePath) throws FileReadException, InvalidFileFormatException {
        List<String> lines;
        try {
            lines = Files.readAllLines(Path.of(filePath), StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new FileReadException("Cannot read the dictionary file " + filePath + ": " + e.getMessage(), e);
        }

        for (int number = 1; number <= lines.size(); number++) {
            String line = lines.get(number - 1).trim();
            if (line.isEmpty()) {
                continue;
            }

            int separator = line.indexOf('|');
            String word = separator < 0 ? "" : line.substring(0, separator).trim();
            String translation = separator < 0 ? "" : line.substring(separator + 1).trim();

            if (word.isEmpty() || translation.isEmpty()) {
                throw new InvalidFileFormatException(
                        String.format(Locale.US, "Line %d does not match the format \"word | translation\": %s", number, line));
            }

            entries.put(word.toLowerCase(Locale.ROOT), translation);
        }

        if (entries.isEmpty()) {
            throw new InvalidFileFormatException("The dictionary file " + filePath + " has no entries");
        }

        keysByLength = new ArrayList<>(entries.keySet());
        keysByLength.sort((a, b) -> Integer.compare(b.length(), a.length()));
    }

    public int size() {
        return entries.size();
    }

    public Map<String, String> getEntries() {
        return Collections.unmodifiableMap(entries);
    }

    public List<String> getKeysByLength() {
        return Collections.unmodifiableList(keysByLength);
    }
}
