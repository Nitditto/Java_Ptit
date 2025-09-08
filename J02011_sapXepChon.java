import java.util.*;

public class J02011_sapXepChon {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    ArrayList<Integer> arr=new ArrayList<Integer>();
    int n = sc.nextInt();
    for (int i = 0; i < n; i++) {
     arr.add(sc.nextInt());
    }
    for(int i=0;i<n-1;i++){
      int min_idx = i;
      for(int j=i+1;j<n;j++){
        int tmp=arr.get(j);
        if(arr.get(min_idx)>tmp){
          min_idx=j;
        }
      }
      Collections.swap(arr, i, min_idx);
      System.out.print("Buoc "+(i+1)+": ");
      for (int x:arr) {
       System.out.print(x+" ");   
      }
      System.out.println();
    }
  }
}