import java.util.Scanner;

public class J01022_xauNhiPhan {
  //độ dài của từng chuỗi arr[i]
  static Long [] arr=new Long[94];
  static char res(int n,Long k){
    if(n==1) return '0';
    if(n==2) return '1';
    if(k<=arr[n-2]) return res(n-2,k);
    return res(n-1,k-arr[n-2]);

  }
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int t=sc.nextInt();
    arr[1]=1L;
    arr[2]=1L;
    for (int i = 3; i <= 93; i++) {
      arr[i]=arr[i-2]+arr[i-1];
    }
    while (t-->0) {
      int n=sc.nextInt();
      Long k=sc.nextLong();
      System.out.println(res(n,k));
    }
  }
}
