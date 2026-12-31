import java.util.*;
public class PrimeNumberSearch {
 public static void main(String[]x){Scanner s=new Scanner(System.in);System.out.print("Lower and upper limits: ");int a=s.nextInt(),b=s.nextInt();for(int n=Math.max(2,a);n<=b;n++){boolean p=true;for(int d=2;d<=n/d;d++)if(n%d==0){p=false;break;}if(!p)continue;System.out.print(n+" ");}}
}