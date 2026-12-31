public class FirstThreeDigitDivisibleBy7And11 {
 public static void main(String[]x){for(int n=100;n<=999;n++){if(n%7!=0||n%11!=0)continue;System.out.println("First number = "+n);break;}}
}