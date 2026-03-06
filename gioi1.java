import java.util.Scanner;

public class gioi1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("tổng của các chữ số: ");
        int n = sc.nextInt();
        int tong = 0;
        if(n < 0) {
            n = Math.abs(n);
        }
                while(n > 0){
                    int chuso = n % 10;
                    tong += chuso;
                    n /= 10;
                }
        System.out.println("tổng các chữ số:" +tong);
            }

        }


