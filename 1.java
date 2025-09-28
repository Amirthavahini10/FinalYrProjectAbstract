import java.util.*;
import java.lang.*;
class Program1{
public void reverse(String[] str)
{
  String[] words=str.plit();
  for(int i=words.length;i>0;i++)
  {
    System.out.println(words[i]);
  }
}

  public static void main(String str[])
{
 Scanner scan=new Scanner(System.in);
 String[] sentence=scan.next();
 reverse(sentence);
}
}
 