import java.util.Scanner

class Info {

    private String _userText;

    public String getUserText() {
        return _userText;
    }

    // Setter checks if text is empty
    public void setUserText(String text) {
        if (text == null || text.trim().equals("")) {
            throw new IllegalArgumentException("You must enter some text.");
        }
        _userText = text;
    }

    // Count spaces in the text
    public int getSpacesCount() {
        int spaceCount = 0;
        for (int i = 0; i < _userText.length(); i++) {
            if (_userText.charAt(i) == ' ') {
                spaceCount++;
            }
        }
        return spaceCount;
    }

    // Count words (assumes only one space between each word)
    public int getWordsCount() {
        String temp = _userText.trim();
        if (temp.equals("")) {
            return 0;
        }
        String[] parts = temp.split(" ");
        return parts.length;
    }

    // Count vowels in the text
    public int getVowelsCount() {
        int vowelTotal = 0;
        for (int i = 0; i < _userText.length(); i++) {
            char c = Character.toLowerCase(_userText.charAt(i));
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                vowelTotal++;
            }
        }
        return vowelTotal;
    }

    // Count letters only (no spaces)
    public int getLettersCount() {
        int letterCount = 0;
        for (int i = 0; i < _userText.length(); i++) {
            char c = _userText.charAt(i);
            if (Character.isLetter(c)) {
                letterCount++;
            }
        }
        return letterCount;
    }
}

public class InfoTest {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        Info info = new Info();

        System.out.print("Please enter your text: ");
        String userInput = scan.nextLine();

        try {
            info.setUserText(userInput);

            System.out.println("\n--- Results ---");
            System.out.println("Spaces: " + info.getSpacesCount());
            System.out.println("Words: " + info.getWordsCount());
            System.out.println("Vowels: " + info.getVowelsCount());
            System.out.println("Letters: " + info.getLettersCount());
        }
        catch (Exception ex) {
            System.out.println(ex.getMessage());
        }

        scan.close();
    }
}
