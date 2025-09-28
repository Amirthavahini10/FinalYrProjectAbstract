import java.util.*;

public class Hellomain {
    public static void main(String[] str) {
        System.out.println("Enter the string");
        Scanner scan = new Scanner(System.in);
        String str1 = scan.nextLine();
        char[] c = str1.toCharArray();
        Stack<Character> st = new Stack<>();

        for (int i = 0; i < c.length; i++) {
            if (c[i] == '{' || c[i] == '(' || c[i] == '[') {
                st.push(c[i]);
            } else if (c[i] == '}') {
                if (!st.isEmpty() && st.peek() == '{') {
                    st.pop();
                } else {
                    System.out.println("Imbalanced");
                    return;
                }
            } else if (c[i] == ']') {
                if (!st.isEmpty() && st.peek() == '[') {
                    st.pop();
                } else {
                    System.out.println("Imbalanced");
                    return;
                }
            } else if (c[i] == ')') {
                if (!st.isEmpty() && st.peek() == '(') {
                    st.pop();
                } else {
                    System.out.println("Imbalanced");
                    return;
                }
            }
        }

        if (st.isEmpty()) {
            System.out.println("Balanced");
        } else {
            System.out.println("Imbalanced");
        }
    }
}
