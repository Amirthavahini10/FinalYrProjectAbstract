import java.lang.*;
import java.util.*;

public class Anagram {
    public void isAnagram(String str1, String str2) {
        char[] c = str1.toCharArray();
        char[] c2 = str2.toCharArray();
        Arrays.sort(c);
        Arrays.sort(c2);
        if (Arrays.equals(c, c2)) {
            System.out.println("ANAGRAM");
        } else {
            System.out.println("Not a ANagram");
        }
    }

    public static void main(String[] str) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the strings :");
        String str1 = scan.next();
        String str2 = scan.next();
        Anagram obj = new Anagram();
        obj.isAnagram(str1, str2);
    }
}