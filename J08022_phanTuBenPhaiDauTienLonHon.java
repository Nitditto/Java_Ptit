
import java.util.Scanner;
import java.util.Stack;

public class J08022_phanTuBenPhaiDauTienLonHon {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int t=sc.nextInt();
    while(t-->0){
      int n=sc.nextInt();
      int a[]=new int[n+1];
      for(int i=0;i<n;i++){
        a[i]=sc.nextInt();
      }
      int res[]=new int[n];
      Stack<Integer>st=new Stack<>();
      for(int i=n-1;i>=0;i--){
        while(!st.isEmpty() && st.peek()<=a[i])
          st.pop();
        res[i]=st.isEmpty() ? -1 : st.peek();
        st.push(a[i]);
      }
      for(int x:res) System.out.print(x+" ");
      System.out.println();
    }
  }
}
