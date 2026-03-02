public class OOPSBannerApp {

    public static void main(String[] args) {

        String[][] letters = {
                printO(),
                printO(),
                printP(),
                printS()
        };

        // print banner row by row
        for (int row = 0; row < letters[0].length; row++) {
            for (String[] letter : letters) {
                System.out.print(letter[row] + "  ");
            }
            System.out.println();
        }
    }

    // Letter O
    public static String[] printO() {
        return new String[]{
                " *** ",
                "*   *",
                "*   *",
                "*   *",
                " *** "
        };
    }

    // Letter P
    public static String[] printP() {
        return new String[]{
                "**** ",
                "*   *",
                "**** ",
                "*    ",
                "*    "
        };
    }

    // Letter S
    public static String[] printS() {
        return new String[]{
                " ****",
                "*    ",
                " *** ",
                "    *",
                "**** "
        };
    }
}