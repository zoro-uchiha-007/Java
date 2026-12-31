import java.util.*;
public class PasswordValidation {
 public static void main(String[]x){Scanner s=new Scanner(System.in);String password="java123";boolean ok=false;for(int i=1;i<=3;i++){System.out.print("Password attempt "+i+": ");if(s.nextLine().equals(password)){System.out.println("Access granted");ok=true;break;}System.out.println("Incorrect password");}if(!ok)System.out.println("Three attempts failed");}
}