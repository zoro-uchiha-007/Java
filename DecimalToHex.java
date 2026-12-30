import java.util.Scanner;

class DecimalToHex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter decimal number: ");
        int n = sc.nextInt();

        String hex = "";

        while (n > 0) {
            int r = n % 16;

            if (r < 10)
                hex = r + hex;
            else
                hex = (char)(r + 55) + hex;

            n = n / 16;
        }

        System.out.println("Hexadecimal: " + (hex.equals("") ? "0" : hex));

        sc.close();
    }
}