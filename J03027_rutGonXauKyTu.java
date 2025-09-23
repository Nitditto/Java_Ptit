
import java.util.Scanner;
import java.util.Stack;

public class J03027_rutGonXauKyTu {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    String s=sc.next();
    if(s.equals(""))
      System.out.println("Empty String");
    else{
      String res="";
      Stack<Character> st=new Stack<>();
      for(int i=0;i<s.length();i++){
        if(!st.isEmpty() && st.peek()==s.charAt(i)){
          st.pop();
        }
        else{
          st.push(s.charAt(i));
        }
      }
      if(st.isEmpty()) System.out.println("Empty String");
      else{
        while(!st.isEmpty()){
          res=st.peek()+res;   
          st.pop();
        }
        System.out.println(res);
      }
    }
  }
}
