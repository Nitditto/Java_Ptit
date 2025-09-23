
import java.util.HashMap;
import java.util.Scanner;

public class J03010_diaChiEmail {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int t=Integer.parseInt(sc.nextLine());
    HashMap<String,Integer> mp = new HashMap<>();
    HashMap<String,Integer> ans=new HashMap<>();
    while(t-->0){
      String s=sc.nextLine();
      String res[]=s.toLowerCase().split(" +");
      String fname=res[res.length-1];
      String remain="";
      for(int i=0;i<res.length-1;i++){
        if(res[i].length()>0)
          remain+=res[i].substring(0,1);
      }
      String name=fname+remain;
      if(!mp.containsKey(name)){
        mp.put(name, 1);
        System.out.println(name+"@ptit.edu.vn");
      }
      else{ 
        int cnt=mp.get(name);
        cnt+=1;
        mp.put(name, cnt);
        System.out.println(name+cnt+"@ptit.edu.vn");
      }
    }
  }
}
