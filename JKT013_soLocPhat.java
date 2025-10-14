
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class JKT013_soLocPhat {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int t=sc.nextInt();
    while(t-->0){
      int n=sc.nextInt();
      ArrayList<String> arr=new ArrayList<>();
      Queue<String>q=new LinkedList<>();
      q.add("6");
      q.add("8");
      while(!q.isEmpty()){
        String x=q.peek();
        if(x.length()>n) break;
        q.poll();
        q.add(x+"6");
        q.add(x+"8");
        arr.add(x);
      }
      Collections.sort(arr,new Comparator<String>(){
        public int compare(String a,String b){
          return Long.compare(Long.parseLong(b),Long.parseLong(a));
        }
      });
      System.out.println(arr.size());
      for(int i=0;i<arr.size();i++){
        System.out.print(arr.get(i)+" ");
      }
      System.out.println();
    }
  }
}
