/**
import java.util.HashMap;

/**
 * OOPSBannerApp UC8 - Use Map for Character Patterns and Render via Function
 * This final version utilizes the Collections Framework (HashMap) and 
 * StringBuilder for an efficient, modular, and scalable banner system.
 * * @author Developer
 * @version 8.0
 */
import java.util.HashMap;

public class OopsBannerApp {

    public static void main(String[] args) {
        // 1. Initialize the character map
        HashMap<Character, String[]> charMap = createCharacterMap();
        
        // 2. Define the message to display
        String message = "OOPS";
        
        // 3. Display the banner using the modular function
        displayBanner(message, charMap);
    }

    // Creates ASCII patterns
    public static HashMap<Character, String[]> createCharacterMap() {
        HashMap<Character, String[]> charMap = new HashMap<>();

        charMap.put('O', new String[]{
            " OOO ", "O   O", "O   O", "O   O", "O   O", "O   O", " OOO "
        });

        charMap.put('P', new String[]{
            "PPPP ", "P   P", "P   P", "PPPP ", "P    ", "P    ", "P    "
        });

        charMap.put('S', new String[]{
            " SSSS", "S    ", "S    ", " SSS ", "    S", "    S", "SSSS "
        });

        return charMap;
    }

    // Displays banner
    public static void displayBanner(String message, HashMap<Character, String[]> charMap) {

        int patternHeight = 7;

        for (int line = 0; line < patternHeight; line++) {
            StringBuilder sb = new StringBuilder();

            for (char ch : message.toUpperCase().toCharArray()) {
                if (charMap.containsKey(ch)) {
                    sb.append(charMap.get(ch)[line]).append("  ");
                }
            }

            System.out.println(sb.toString());
        }
    }
}