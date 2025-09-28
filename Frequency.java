import java.util.*;
import java.lang.*;

public class Frequency {
    public void compress(String str1, StringBuilder sb) {
        int count = 1;
        for (int i = 0; i < str1.length() - 1; i++) {
            if (str1.charAt(i) == str1.charAt(i + 1)) {
                count++;
            } else {
                sb.append(str1.charAt(i));
                sb.append(count);
                count = 1;
                if (str1.charAt(i) != str1.charAt(i + 1)) {
                    //sb.append(str1.charAt(i));
                    //sb.append(count);
                }
            }

        }
        sb.append(str1.charAt(str1.length() - 1));
        sb.append(count);
        System.out.println(sb.toString());

    }

    public static void main(String[] str) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the string to compress:");
        String str1 = scan.nextLine();
        Frequency obj = new Frequency();
        StringBuilder sb = new StringBuilder();
        obj.compress(str1, sb);

    }

}