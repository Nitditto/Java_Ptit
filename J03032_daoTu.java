
import java.util.Scanner;

public class J03032_daoTu {
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int t=sc.nextInt();
    sc.nextLine();
    while(t-->0){
      String s=sc.nextLine();
      String res[]=s.split(" +");
      for(int i=0;i<res.length;i++){
        for(int j=res[i].length()-1;j>=0;j--){
          System.out.print(res[i].charAt(j));
        }
        System.out.print(" ");
      }
      System.out.println();
    }
  }
}
