import java.io.*;
import java.math.*;
import java.util.*;

public class Bai3{
  public static void main(String[] args) throws Exception{
    Scanner sc = new Scanner(new File("DATA.in"));
    BigInteger sum = new BigInteger("0"), mul = new BigInteger("1");
    HashSet<BigInteger> se = new HashSet<>();
    while(sc.hasNext()){
      BigInteger n = sc.nextBigInteger();
      se.add(n);
    }
    for(BigInteger i : se){
      sum = sum.add(i);
      mul = mul.multiply(i);
    }
    System.out.println(sum);
    System.out.println(mul);
    sc.close();
  }
}