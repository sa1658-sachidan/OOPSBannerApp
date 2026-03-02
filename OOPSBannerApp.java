public class OOPSBannerApp {
    public static void main(String[] args) {

        String[] banner = {
                String.join("", "*","*","*","*","*","*","*"),
                String.join("", "*"," "," "," "," "," ","*"),
                String.join("", "*"," ","J","A","V","A"," ","*"),
                String.join("", "*"," ","O","O","P","S"," ","*"),
                String.join("", "*"," ","A","P","P"," "," ","*"),
                String.join("", "*"," "," "," "," "," ","*"),
                String.join("", "*","*","*","*","*","*","*")
        };

        // enhanced for loop
        for (String line : banner) {
            System.out.println(line);
        }
    }
}