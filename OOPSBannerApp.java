import java.util.HashMap;
import java.util.Map;

public class OOPSBannerApp {

    public static void main(String[] args) {

        String word = "OOPS";

        // print row by row
        for (int row = 0; row < 5; row++) {
            for (char ch : word.toCharArray()) {
                System.out.print(CharacterPattern.getPattern(ch)[row] + "  ");
            }
            System.out.println();
        }
    }
}