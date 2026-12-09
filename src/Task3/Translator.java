package Task3;

public class Translator {

    private final Dictionary dictionary;

    public Translator(Dictionary dictionary) {
        this.dictionary = dictionary;
    }

    public String translate(String text) {
        StringBuilder result = new StringBuilder();
        int position = 0;

        while (position < text.length()) {
            String match = findEntryAt(text, position);
            if (match == null) {
                result.append(text.charAt(position));
                position++;
            } else {
                result.append(dictionary.getEntries().get(match));
                position += match.length();
            }
        }

        return result.toString();
    }

    private String findEntryAt(String text, int start) {
        for (String key : dictionary.getKeysByLength()) {
            if (text.regionMatches(true, start, key, 0, key.length())
                    && boundaryBefore(text, start) && boundaryAfter(text, start + key.length())) {
                return key;
            }
        }
        return null;
    }

    private boolean boundaryBefore(String text, int index) {
        return index == 0 || !Character.isLetterOrDigit(text.charAt(index - 1));
    }

    private boolean boundaryAfter(String text, int index) {
        return index >= text.length() || !Character.isLetterOrDigit(text.charAt(index));
    }
}
