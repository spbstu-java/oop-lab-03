package lab03.src;
import java.util.*;

public class Translator {
    private final Dictionary dictionary;

    public Translator(Dictionary dictionary) {
        this.dictionary = dictionary;
    }

    public String translate(String text) {
        // Получаем ключи и сортируем их по убыванию длины.
        List<String> keys = new ArrayList<>(dictionary.getEntries().keySet());
        keys.sort((a, b) -> b.length() - a.length());

        StringBuilder result = new StringBuilder();
        String lowerText = text.toLowerCase();
        int i = 0;

        // 2. Посимвольно проходим по тексту
        while (i < text.length()) {
            boolean matched = false;
            
            // Пытаемся найти совпадение с ключом, начиная с текущей позиции
            for (String key : keys) {
                if (lowerText.startsWith(key, i)) {
                    result.append(dictionary.getEntries().get(key));
                    i += key.length(); // сдвигаем указатель на длину найденной фразы
                    matched = true;
                    break; // переходим к следующему символу после фразы
                }
            }

            // Если совпадений не найдено, просто копируем текущий символ
            if (!matched) {
                result.append(text.charAt(i));
                i++;
            }
        }

        return result.toString();
    }
}