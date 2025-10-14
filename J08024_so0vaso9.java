
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class J08024_so0vaso9 {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int t=sc.nextInt();
    while(t-->0){
      int n=sc.nextInt();
      Queue<Integer>q=new LinkedList<>();
      q.add(9);
      while(!q.isEmpty()){
        Integer x=q.peek();
        if(x%n==0) break;
        q.poll();
        q.add(x*10);
        q.add(x*10+9);
      }
      System.out.println(q.peek());
    }
  }
}
