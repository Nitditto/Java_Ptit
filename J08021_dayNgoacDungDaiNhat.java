import java.util.Scanner;
import java.util.Stack;

public class J08021_dayNgoacDungDaiNhat {
  public static boolean isMatching(char open, char close) {
    return (open == '(' && close == ')') ||
           (open == '[' && close == ']') ||
           (open == '{' && close == '}');
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    while (t-- > 0) {
      String s = sc.next();
      Stack<Integer> indexStack = new Stack<>();
      Stack<Character> charStack = new Stack<>();
      indexStack.push(-1); // mốc ban đầu
      int maxLen = 0;

      for (int i = 0; i < s.length(); i++) {
        char c = s.charAt(i);
        if (c == '(' || c == '[' || c == '{') {
          indexStack.push(i);
          charStack.push(c);
        } else {
          if (!charStack.isEmpty() && isMatching(charStack.peek(), c)) {
            charStack.pop();
            indexStack.pop();
            maxLen = Math.max(maxLen, i - indexStack.peek());
          } else {
            indexStack.push(i);
            charStack.clear();
          }
        }
      }

      System.out.println(maxLen);
    }
  }
}