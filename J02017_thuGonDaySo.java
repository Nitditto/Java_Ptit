
import java.util.*;

public class J02017_thuGonDaySo {
  public static void main(String[] args) {
    Scanner sc = new  Scanner(System.in);
    int n=sc.nextInt();
    ArrayList<Integer>a=new ArrayList<>();
    Stack<Integer> st=new Stack<>();
    for (int i = 0; i < n; i++) {
     int x=sc.nextInt();
     if(!st.empty() && (x+st.peek())%2==0){
      st.pop();
     }
     else
      st.push(x);
    }
    System.out.println(st.size());
  }
}
