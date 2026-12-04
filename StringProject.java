public class StringProject {
    private String myString;

    public StringProject(String str) {
        myString = str;
    }

    public String reverseCase() {
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < myString.length(); i++) {
            char c = myString.charAt(i);
            if (Character.isUpperCase(c)) {
                result.append(Character.toLowerCase(c));
            } else if (Character.isLowerCase(c)) {
                result.append(Character.toUpperCase(c));
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }

    public int characterCount(String character) {
        if (character == null || character.isEmpty()) {
            return 0;
        }
        int count = 0;
        char target = character.charAt(0);
        for (int i = 0; i < myString.length(); i++) {
            if (myString.charAt(i) == target) {
                count++;
            }
        }
        return count;
    }

    public String reverseString() {
        return new StringBuilder(myString).reverse().toString();
    }

    public String eachWordOnALine() {
        return myString.replace(" ", "\n");
    }

    public int wordCount() {
        if (myString == null || myString.trim().isEmpty()) {
            return 0;
        }
        String[] words = myString.trim().split("\\s+");
        return words.length;
    }

    public int characterCount() {
        int count = 0;
        for (int i = 0; i < myString.length(); i++) {
            if (!Character.isWhitespace(myString.charAt(i))) {
                count++;
            }
        }
        return count;
    }

    public double avgWordLength() {
        int words = wordCount();
        if (words == 0) {
            return 0.0;
        }
        return (double) characterCount() / words;
    }

    public int vowelCount() {
        int count = 0;
        String vowels = "aeiouAEIOU";
        for (int i = 0; i < myString.length(); i++) {
            if (vowels.indexOf(myString.charAt(i)) != -1) {
                count++;
            }
        }
        return count;
    }

    public int substrCount(String str) {
        if (str == null || str.isEmpty() || myString == null) {
            return 0;
        }
        int count = 0;
        int index = 0;
        while ((index = myString.indexOf(str, index)) != -1) {
            count++;
            index += str.length();
        }
        return count;
    }

    public boolean isPalindrome() {
        StringBuilder clean = new StringBuilder();
        for (int i = 0; i < myString.length(); i++) {
            char c = myString.charAt(i);
            if (Character.isLetterOrDigit(c)) {
                clean.append(Character.toLowerCase(c));
            }
        }
        String cleaned = clean.toString();
        String reversed = clean.reverse().toString();
        return cleaned.equals(reversed);
    }

    @Override
    public String toString() {
        return myString;
    }
}
