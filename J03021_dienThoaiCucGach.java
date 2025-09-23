
import java.util.*;

public class J03021_dienThoaiCucGach {
  public static String check(String s){
    int l=0, r=s.length()-1;
    while(l<=r){
      if(s.charAt(l)!=s.charAt(r)){
        return "NO";
      }
      l++; r--;
    }
    return "YES";
  }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    HashMap<Character, Integer> mp = new HashMap<Character,Integer>();
    for(char i='A';i<='Z';i++){
      if(i=='A' || i=='B' || i=='C'){
        mp.put(i,2);
      }
      else if(i=='D' || i=='E' || i=='F'){
        mp.put(i,3);
      }
      else if(i=='G' || i=='H' || i=='I'){
        mp.put(i,4);
      }
      else if(i=='J' || i=='K' || i=='L'){
        mp.put(i,5);
      }
      else if(i=='M' || i=='N' || i=='O'){
        mp.put(i,6);
      }
      else if(i=='P' || i=='Q' || i=='R' || i=='S'){
        mp.put(i,7);
      }
      else if(i=='T' || i=='U' || i=='V'){
        mp.put(i,8);
      }
      else if(i=='W' || i=='X' || i=='Y' || i=='Z'){
        mp.put(i,9);
      }
    }
    int t=sc.nextInt();
    while(t-->0){
      String s=sc.next().toUpperCase();
      String res="";
      for(int i=0;i<s.length();i++){
        if(Character.isLetter(s.charAt(i))){
          res+=mp.get(s.charAt(i));
        }
        else{
          res="NO";
          break;
        }
      }
      if(!res.isEmpty())
        System.out.println(check(res));
      else System.out.println("NO");
    }
  }
}
