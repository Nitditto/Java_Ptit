
import java.util.*;

public class J02013_sapXepNoiBot {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int n=sc.nextInt();
    ArrayList<Integer>arr=new ArrayList<Integer>();
    for(int i=0;i<n;i++) arr.add(sc.nextInt());
    for(int i=0;i<n-1;i++){
      boolean swapp=false;
      for(int j=0;j<n-1;j++){
        if(arr.get(j)>arr.get(j+1)){
          Collections.swap(arr, j+1, j);
          swapp=true;
        }
      }
      if(swapp){
        System.out.print("Buoc "+(i+1)+": ");
        for(int x:arr) System.out.print(x+" ");
        System.out.println();
      }
    }
  }
}
