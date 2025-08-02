//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println(encode("aaaabbbccc".toCharArray()));
        System.out.println(encode("abbbcdddd".toCharArray()));
    }

    public static String encode(char[] str) {
        if (str.length == 0) {
            return "";
        }

        StringBuilder encodedString = new StringBuilder();
        char currChar = str[0];
        int currCharCounter = 1;
        for (int i = 1; i < str.length; i++) {
            char ch = str[i];
            if (currChar == ch) {
                currCharCounter++;
            } else {
                encodedString.append(currChar);
                encodedString.append(currCharCounter);
                currChar = ch;
                currCharCounter = 1;
            }
        }

        encodedString.append(currChar);
        encodedString.append(currCharCounter);
        return encodedString.toString();
    }
}