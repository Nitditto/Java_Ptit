
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

class Pair<F, S>{
  private F first;
  private S second;
  public Pair(F first, S second){
    this.first=first;
    this.second=second;
  }
  static boolean nt(int n){
    for(int i=2;i*i<=n;i++){
      if(n%i==0) return false;
    }
    return n>=2;
  }
  public boolean isPrime(){
    return nt((Integer)first) && nt((Integer)second);
  }
  @Override
  public String toString(){
    return first+" "+second;
  }
}
public class J07017_lopPAIR {
  public static void main(String[] args) throws IOException{
    Scanner sc=new Scanner(new File("DATA.in"));
    int t=sc.nextInt();
    while(t-->0){
      int n=sc.nextInt();
      int ok=-1;
      for(int i=2;i<=n/2;i++){
        Pair<Integer,Integer>p=new Pair<>(i,n-i);
        if(p.isPrime()){
          System.out.println(p);
          ok=1;
          break;
        }
      }
      if(ok==-1) System.out.println(-1);
    }
  }
}
