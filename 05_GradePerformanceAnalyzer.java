import java.util.*;
public class GradePerformanceAnalyzer {
 public static void main(String[]x){Scanner s=new Scanner(System.in);System.out.print("Grade A/B/C/D/F: ");char g=Character.toUpperCase(s.next().charAt(0));switch(g){case 'A':System.out.println("Excellent - outstanding work");break;case 'B':System.out.println("Very good - keep it up");break;case 'C':System.out.println("Good - satisfactory");break;case 'D':System.out.println("Pass - needs improvement");break;case 'F':System.out.println("Fail - more practice required");break;default:System.out.println("Invalid grade");}}
}