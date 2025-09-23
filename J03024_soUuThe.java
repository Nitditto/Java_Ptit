
import java.util.Scanner;

public class J03024_soUuThe {
  public static String check(String s){
    if(s.charAt(0)=='0') return "INVALID";
    int cnt=0;
    for(int i=0;i<s.length();i++){
      if(Character.isDigit(s.charAt(i))){
        if((s.charAt(i)-'0')%2==0){
          cnt+=1;
        }
        else cnt-=1;
      }
      else{
        return "INVALID";
      }
    }
    if((cnt>0 && s.length()%2==0) || (cnt<0 && s.length()%2!=0)){
      return "YES";
    }
    return "NO";
  }
  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    int t=sc.nextInt();
    while(t-->0){
      String s=sc.next();
      System.out.println(check(s));
    }
  }
}
