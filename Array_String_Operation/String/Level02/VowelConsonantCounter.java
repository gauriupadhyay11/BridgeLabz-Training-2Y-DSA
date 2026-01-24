import java.util.*;

public class VowelConsonantCounter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String text = sc.nextLine();

        int[] result = countVowelsConsonants(text);

        System.out.println("Vowels: " + result[0]);
        System.out.println("Consonants: " + result[1]);
    }

    public static String checkCharType(char ch) {
        if (ch >= 'A' && ch <= 'Z') {
            ch = (char)(ch + 32);
        }

        if (ch >= 'a' && ch <= 'z') {
            if (ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u') {
                return "Vowel";
            } else {
                return "Consonant";
            }
        }

        return "NotLetter";
    }

    public static int[] countVowelsConsonants(String s) {
        int vowels = 0;
        int consonants = 0;

        int index = 0;
        while (true) {
            try {
                char ch = s.charAt(index);
                String type = checkCharType(ch);

                if (type.equals("Vowel")) vowels++;
                else if (type.equals("Consonant")) consonants++;

                index++;
            } catch (Exception e) {
                break;
            }
        }

        return new int[]{vowels, consonants};
    }
}
