import java.util.*;
public class DaysAndWorkingHours {
 public static void main(String[]x){Scanner s=new Scanner(System.in);System.out.print("Day (1=Mon ... 7=Sun): ");int d=s.nextInt();switch(d){case 1:case 2:case 3:case 4:case 5:System.out.println("8 working hours");break;case 6:System.out.println("4 working hours");break;case 7:System.out.println("Weekend: 0 working hours");break;default:System.out.println("Invalid day");}}
}