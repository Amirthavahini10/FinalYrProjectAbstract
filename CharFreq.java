import java.util.*;
import java.lang.*;

public class CharFreq {
    public static void main(String[] str) {
        CharFreq obj = new CharFreq();
        Scanner scan = new Scanner(System.in);
        String str1 = scan.nextLine();
        String[] words = str1.split(" ");
        HashMap<String, Integer> freq = new HashMap<>();

        for (int i = 0; i < words.length; i++) {
            freq.put(words[i], freq.getOrDefault(words[i], 0) + 1);
        }
        System.out.println(freq.toString());
        HashSet<String> f = new HashSet<>(freq.keySet());
        System.out.println(f.toString());
    }
}