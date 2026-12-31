import java.util.*;
public class StudentMarksProcessing {
 public static void main(String[]x){Scanner s=new Scanner(System.in);int sum=0,count=0;for(int i=1;i<=10;i++){System.out.print("Marks student "+i+" (-1 to stop): ");int m=s.nextInt();if(m==-1)break;if(m<0||m>100){System.out.println("Invalid; skipped");continue;}sum+=m;count++;}if(count==0)System.out.println("No valid marks");else System.out.println("Average = "+(sum/(double)count));}
}