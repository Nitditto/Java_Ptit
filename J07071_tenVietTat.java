import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Scanner;

class NAME{
  public String name;
  public String ho;
  public String ten;
  public String vt="";
  public NAME(String name){
    this.name=name;
    String cur[]=name.split("\\s+");
    this.ten=cur[cur.length-1];
    this.ho=cur[0];
    for(int i=0;i<cur.length;i++){
      this.vt+=String.valueOf(cur[i].charAt(0));
    }
  }
  public void display(){
    System.out.println(name);
  }
}
public class J07071_tenVietTat {
  public static void main(String[] args) throws IOException{
    Scanner sc=new Scanner(new File("DANHSACH.in"));
    int n=Integer.parseInt(sc.nextLine());
    ArrayList<NAME> arr=new ArrayList<>();
    HashMap<String,String>mp=new HashMap<>();
    for(int i=0;i<n;i++){
      String x=sc.nextLine().trim();
      NAME name=new NAME(x);
      arr.add(name);
    }
    Collections.sort(arr,new Comparator<NAME>(){
      public int compare(NAME a,NAME b){
        if(a.ten!=b.ten) return a.ten.compareTo(b.ten);
        return a.ho.compareTo(b.ho);
      }
    });
    int m=Integer.parseInt(sc.nextLine());
    while(m-->0){
      String s[]=sc.nextLine().trim().split("\\.");
      String res=String.join("", s);
      for(NAME x:arr){
        if(x.vt.length()!=res.length()) continue;
          boolean ok=true;
          for(int k=0;k<res.length();k++){
            if((res.charAt(k) != '*') && (x.vt.charAt(k)!=res.charAt(k))){
              ok = false;
              break;
            }
          }
          if (ok) x.display(); 
      }
    }
  }
}
