import java.nio.charset.StandardCharsets;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        String fileName = args.length > 0 ? args[0] : "dictionary.txt";
        Dictionary dictionary;
        try {
            dictionary = new DictionaryReader().read(toPath(fileName));
        } catch (FileReadException | InvalidFileFormatException e) {
            System.err.println(e.getMessage());
            return;
        }

        System.out.println("Словарь загружен (" + dictionary.size() + " записей).");
        System.out.println("Введите текст для перевода. Пустая строка завершает программу.");

        Translator translator = new Translator(dictionary);
        try (Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)) {
            while (true) {
                System.out.print("> ");
                if (!scanner.hasNextLine()) {
                    break;
                }
                String line = scanner.nextLine();
                if (line.isBlank()) {
                    break;
                }
                System.out.println(translator.translate(line));
            }
        }
    }

    private static Path toPath(String value) throws FileReadException {
        try {
            return Path.of(value);
        } catch (InvalidPathException e) {
            throw new FileReadException("Некорректный путь к файлу: " + value, e);
        }
    }
}
