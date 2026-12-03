public class Main {

    static String encrypt(String text, int rails) {

        StringBuilder[] fence = new StringBuilder[rails];

        for (int i = 0; i < rails; i++)
            fence[i] = new StringBuilder();

        int row = 0;
        boolean down = true;

        for (char ch : text.toCharArray()) {

            fence[row].append(ch);

            System.out.println("Character: " + ch);
            for (int i = 0; i < rails; i++) {
                System.out.println("Rail " + (i + 1) + ": " + fence[i]);
            }
            System.out.println();

            if (row == 0)
                down = true;
            else if (row == rails - 1)
                down = false;

            row += down ? 1 : -1;
        }

        StringBuilder result = new StringBuilder();

        for (StringBuilder rail : fence)
            result.append(rail);

        return result.toString();
    }

    public static void main(String[] args) {

        String text = "HELLOWORLD";
        int rails = 3;

        String encrypted = encrypt(text, rails);

        System.out.println("Original  : " + text);
        System.out.println("Encrypted : " + encrypted);
    }
}