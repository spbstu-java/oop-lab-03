package lab03.src;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Dictionary dictionary = new Dictionary();

        try {
            dictionary.loadFromFile("dictionary.txt");
        } catch (InvalidFileFormatException | FileReadException e) {
            System.err.println("Ошибка загрузки словаря: " + e.getMessage());
            return;
        }

        Translator translator = new Translator(dictionary);
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите текст для перевода (или 'exit' для выхода):");
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            if (line.equalsIgnoreCase("exit")) break;

            String translated = translator.translate(line);
            System.out.println("Перевод: " + translated);
        }

        scanner.close();
    }
}