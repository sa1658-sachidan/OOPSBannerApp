import java.util.HashMap;
import java.util.Map;

public class OOPSBannerApp {

    // Map to store character patterns
    static Map<Character, String[]> patternMap = new HashMap<>();

    public static void main(String[] args) {

        loadPatterns();   // store patterns

        String word = "OOPS";

        renderBanner(word);   // print banner
    }

    // store all patterns in map
    public static void loadPatterns() {

        patternMap.put('O', new String[]{
                " *** ",
                "*   *",
                "*   *",
                "*   *",
                " *** "
        });

        patternMap.put('P', new String[]{
                "**** ",
                "*   *",
                "**** ",
                "*    ",
                "*    "
        });

        patternMap.put('S', new String[]{
                " ****",
                "*    ",
                " *** ",
                "    *",
                "**** "
        });
    }

    // function to render banner
    public static void renderBanner(String word) {

        for (int row = 0; row < 5; row++) {
            for (char ch : word.toCharArray()) {

                String[] pattern = patternMap.getOrDefault(ch, new String[]{
                        "     ",
                        "     ",
                        "     ",
                        "     ",
                        "     "
                });

                System.out.print(pattern[row] + "  ");
            }
            System.out.println();
        }
    }
}