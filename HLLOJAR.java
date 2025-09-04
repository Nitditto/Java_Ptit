import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Subject {
  private String code;
  private String name;
  private int credits;
  public Subject(String code, String name, int cresdits){
    this.code=code;
    this.name=name;
    this.credits=cresdits;
  }
  public int getCredits(){
    return credits;
  }
  public String getName(){
    return name;
  }
  public String getCode(){
    return code;
  }
}
class Student{
  private String id;
  private String name;
  public Student(String id, String name){
    this.id=id;
    this.name=name;
  }
  public String getId(){
    return id;
  }
  public String getName(){
    return name;
  }
}
class Rule{
  private String id; 
  private String name;
  private double feePerCredit;
  public Rule(String id, String name, double feeCredit){
    this.id=id;
    this.name=name;
    this.feePerCredit=feeCredit;
  }
  public String getId(){
    return id;
  }
  public String getName(){
    return name;
  }
  public double getFeePerCredit(){
    return feePerCredit;
  }
}
class Invoice{
  private Student student;
  private List<Subject> subjects;
  private Rule rule;
  public Invoice(Student student, List<Subject>subjects,  Rule rule){
    this.student = student;
    this.subjects = subjects;
    this.rule = rule;
  }
  public Student getStudent(){
    return student;
  }
  public List<Subject> getSubjects(){
    return subjects;
  }
  public double getFee(){
    int totalCredits = 0;
    for(Subject subject: subjects){
      totalCredits+=subject.getCredits();
    }
    return rule.getFeePerCredit()*totalCredits;
  }
  public Rule getRule(){
    return rule;
  }
}
class InvoiceView{
  public static void show(Invoice invoice) {
    System.out.println("Mã sinh viên: " + invoice.getStudent().getId());
    System.out.println("Họ tên: " + invoice.getStudent().getName());
    System.out.println("Các môn học:");
    for(Subject subject : invoice.getSubjects()){
      System.out.println(subject.getName());
    }
    System.out.println("Học phí phải nộp là: "+invoice.getFee());
    System.out.println("Theo QĐ: "+ invoice.getRule().getId());
  }
}
class PaymentController{
  public Invoice getInvoice(){
    Scanner sc = new Scanner(System.in);
    String id=sc.nextLine();
    String name=sc.nextLine();
    Student student = new Student(id, name);
    int n = Integer.parseInt(sc.nextLine());
    List<Subject> subjects = new ArrayList<>();
    for (int i = 0; i < n; i++) {
      String code = sc.nextLine();
      String subName=sc.nextLine();
      int credits = Integer.parseInt(sc.nextLine());
      subjects.add(new Subject(code, subName, credits));
    }
    String ruleId=sc.nextLine();
    String ruleName=sc.nextLine();
    double feePerCredit = Double.parseDouble(sc.nextLine());
    Rule rule = new Rule(ruleId,ruleName,feePerCredit);
    return new Invoice(student, subjects, rule);
  }
}
public class HLLOJAR {
  public static void main(String[] args) {
        PaymentController pc = new PaymentController();
        //Output for test
        Invoice invoice = pc.getInvoice();
        InvoiceView.show(invoice);
    }
}
