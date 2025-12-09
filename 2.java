import java.util.Scanner;

public class TinhTongChuSo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n, sum = 0;
        
        System.out.print("Nhập số nguyên N: ");
        n = scanner.nextInt();
        
        n = Math.abs(n);
        
        if (n == 0) {
            sum = 0;
        } else {
            while (n > 0) {
                sum += n % 10;
                n /= 10;
            }
        }
        
        System.out.println("Tổng các chữ số là: " + sum);
        
        scanner.close();
    }
}
