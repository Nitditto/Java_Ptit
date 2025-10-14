import java.util.Arrays;
import java.util.Scanner;
import java.util.Stack;

public class JKT014_dauTuChungKhoan {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int t=sc.nextInt();
    while(t-->0){
      int n=sc.nextInt();
      Stack<Integer>st =new Stack<>();
      int a[]=new int[n];
      for(int i=0;i<n;i++) a[i]=sc.nextInt();
      int b[]=new int[n];
      Arrays.fill(b, 1);
      for(int i=0;i<n;i++){
        while (!st.isEmpty() && a[st.peek()]<=a[i]) {
          b[i]+=b[st.peek()];
          st.pop();
        }
        st.push(i);
      }
      // while(!st.isEmpty()){
      //   b[st.peek()]=1;
      //   st.pop();
      // }
      for(int i=0;i<n;i++){
        System.out.print(b[i]+" ");
      }
      System.out.println();
    }
  }
}