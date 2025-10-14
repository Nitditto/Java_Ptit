
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

class MT{
  private int n,m,i;
  public MT(int n,int m,int i){
    this.n=n;
    this.m=m;
    this.i=i;
  }
}
public class J07076_sapXepMT {
  public static void main(String[] args) throws IOException{
    Scanner sc=new Scanner(new File("MATRIX.in"));
    int t=sc.nextInt();
    while(t-->0){
      int n=sc.nextInt(), m=sc.nextInt(), ix=sc.nextInt()-1;
      ArrayList<ArrayList<Integer>>arr=new ArrayList<>();
      for(int i=0;i<n;i++){
        ArrayList<Integer> row=new ArrayList<>();
        for(int j=0;j<m;j++){
          row.add(sc.nextInt());
        }
        arr.add(row);
      }
      ArrayList<Integer>col=new ArrayList<>();
      for(int i=0;i<n;i++){
        col.add(arr.get(i).get(ix));
      }
      Collections.sort(col);
      for(int i=0;i<n;i++){ 
        arr.get(i).set(ix, col.get(i));
      }
      for(int i=0;i<n;i++){
        for(int j=0;j<m;j++){
          System.out.print(arr.get(i).get(j)+" ");
        }
        System.out.println();
      }
    }

  }
}
