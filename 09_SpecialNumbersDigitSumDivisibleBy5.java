public class SpecialNumbersDigitSumDivisibleBy5 {
 public static void main(String[]x){int count=0;for(int n=1;n<=1000;n++){int t=n,sum=0;while(t>0){sum+=t%10;t/=10;}if(sum%5!=0)continue;System.out.println(n);if(++count==5)break;}}
}