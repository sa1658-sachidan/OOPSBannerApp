import java.util.HashMap;
import java.util.Map;

public class CharacterPattern {

    private static final Map<Character, String[]> patternMap = new HashMap<>();

    static {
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

    public static String[] getPattern(char ch) {
        return patternMap.getOrDefault(ch, new String[]{
                "     ",
                "     ",
                "     ",
                "     ",
                "     "
        });
    }
}