import java.util.*;
public class MenuDrivenNumberSystemConverter {
 static String convert(int n,int base){String d="0123456789ABCDEF",s=""; if(n==0)return "0"; while(n>0){s=d.charAt(n%base)+s;n/=base;}return s;}
 public static void main(String[]x){Scanner s=new Scanner(System.in);System.out.print("Decimal number: ");int n=s.nextInt();System.out.println("1.Binary 2.Octal 3.Hexadecimal");int c=s.nextInt();switch(c){case 1:System.out.println(convert(n,2));break;case 2:System.out.println(convert(n,8));break;case 3:System.out.println(convert(n,16));break;default:System.out.println("Invalid choice");}}
}