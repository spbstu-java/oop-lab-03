import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Translator {

    private final List<Map.Entry<String, String>> dictionary;

    private static final Pattern WORD_PATTERN =
            Pattern.compile("[\\p{L}\\p{N}_]+");

    public Translator(Map<String, String> dictionary) {
        this.dictionary = new ArrayList<>(dictionary.entrySet());

        this.dictionary.sort(
                (a, b) -> Integer.compare(
                        b.getKey().length(),
                        a.getKey().length()
                )
        );
    }

    public String translate(String text) {
        Matcher matcher = WORD_PATTERN.matcher(text);

        List<Word> words = new ArrayList<>();

        while (matcher.find()) {
            words.add(new Word(
                    matcher.start(),
                    matcher.end(),
                    matcher.group().toLowerCase(Locale.ROOT)
            ));
        }

        StringBuilder result = new StringBuilder();

        int cursor = 0;
        int i = 0;

        while (i < words.size()) {
            Word current = words.get(i);
            result.append(text, cursor, current.start);
            Map.Entry<String, String> bestMatch = null;
            int bestEnd = -1;

            for (Map.Entry<String, String> entry : dictionary) {
                String[] phrase = entry.getKey().split("\\s");
                if (i + phrase.length > words.size()) {
                    continue;
                }

                boolean matches = true;

                for (int j = 0; j < phrase.length; j++) {
                    Word currentWord = words.get(i + j);
                    if (!currentWord.value.equals(phrase[j])) {
                        matches = false;
                        break;
                    }

                    if (j > 0) {
                        Word previousWord = words.get(i + j - 1);
                        String separator = text.substring(
                                previousWord.end,
                                currentWord.start
                        );

                        if (!separator.isBlank()) {
                            matches = false;
                            break;
                        }
                    }
                }

                if (matches) {
                    bestMatch = entry;
                    bestEnd = i + phrase.length;
                    break;
                }
            }

            if (bestMatch != null) {
                result.append(bestMatch.getValue());
                cursor = words.get(bestEnd - 1).end;
                i = bestEnd;

            } else {
                result.append(text, current.start, current.end);
                cursor = current.end;
                i++;
            }
        }
        result.append(text.substring(cursor));
        return result.toString();
    }

    private static class Word {
        int start;
        int end;
        String value;

        Word(int start, int end, String value) {
            this.start = start;
            this.end = end;
            this.value = value;
        }
    }
}