
import java.util.Scanner;
import java.util.Stack;

public class J08020_kiemTraDayNgoacDung {
  public static boolean check(Character a, Character b){
    if(a=='(' && b==')') return true;
    else if(a=='[' && b==']') return  true;
    return a=='{' && b=='}';
  }
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    while(n-->0){
      String s=sc.next();
      if(s.equals("")) System.out.println("YES");
      else{
        boolean ok=true;
        Stack<Character>st=new Stack<>();
        for(int i=0;i<s.length();i++){
          if(s.charAt(i)=='(' || s.charAt(i)=='[' || s.charAt(i)=='{'){
            st.add(s.charAt(i));
          }
          else{
            if(st.empty()){
              System.out.println("NO");
              ok=false;
              break;
            }
            else{
              if(st.empty()){
                System.out.println("NO");
                ok=false;
                break;
              }
              else if(check(st.peek(),s.charAt(i))){
                st.pop();
              }
              else{
                System.out.println("NO");
                ok=false;
                break;
              }
            }
          }
        }
        if(ok){
          System.out.println("YES");
        }
      }
    }
  }
}
