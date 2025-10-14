
import java.io.File;
import java.io.IOException;
import java.util.*;

class HM{
  public String name;
  public String ho;
  public String ten;
  public String dem;
  public HM(String name){
    this.name=CH(name);
    String s[]=name.toLowerCase().split("\\s+");
    this.ho=s[0];
    this.ten=s[s.length-1];
    String tmp="";
    for(int i=1;i<s.length-1;i++){
      tmp+=s[i]+" ";
    }
    this.dem=tmp;
  }
  public void display(){
    System.out.println(name);
  }
  public static String CH(String s){
    String res[]=s.toLowerCase().split("\\s+");
    String tmp="";
    for(int i=0;i<res.length;i++){
      tmp+=String.valueOf(res[i].charAt(0)).toUpperCase()+res[i].substring(1)+" ";
    }
    return tmp;
  }
}
public class J07072_chuanHoaVaSapXep {
  public static void main(String[] args) throws IOException{
    Scanner sc=new Scanner(new File("DANHSACH.in"));
    ArrayList<HM>arr=new ArrayList<>();
    while(sc.hasNextLine()){
      HM human=new HM(sc.nextLine().trim());
      arr.add(human);
    }
    Collections.sort(arr,new Comparator<HM>(){
      public int compare(HM a,HM b){
        if(!a.ten.equals(b.ten)) return a.ten.compareTo(b.ten);
        else if(!a.ho.equals(b.ho)) return a.ho.compareTo(b.ho);
        return a.dem.compareTo(b.dem);
      }
    });
    for(HM x:arr){
      x.display();
    }
  }
}
