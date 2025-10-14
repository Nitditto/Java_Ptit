
import java.util.Scanner;
import java.util.Stack;

public class JKT015_goBanPhim {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    String s=sc.nextLine().trim();
    Stack<Character>st1=new Stack<>();
    Stack<Character>st2=new Stack<>(); 
    for(int i=0;i<s.length();i++){
      char c=s.charAt(i);
      if(c=='<'){
        if(!st1.isEmpty()){
          st2.push(st1.pop());
        }
      }
      else if(c=='>'){
        if(!st2.isEmpty()){
          st1.push(st2.pop());
        }
      }
      else if(c=='-'){
        if(!st1.isEmpty()) st1.pop();
      }
      else {
        st1.push(c);
      }
    }
    while(!st2.isEmpty()){
      st1.push(st2.pop());
    }
    String res="";
    while(!st1.isEmpty()){
      res=st1.pop()+res;
    }
    System.out.println(res);
  }
}

