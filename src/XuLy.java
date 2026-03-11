import java.util.Scanner;

public class XuLy {

	public XuLy() {
		// TODO Auto-generated constructor stub
	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        int n;

        // Nhập số nguyên dương
        do {
            System.out.print("Nhập số nguyên dương lớn hơn 0: ");
            n = sc.nextInt();
            if (n <= 0) {
                System.out.println("Vui lòng nhập lại!");
            }
        } while (n <= 0);

        int tong = 0;
        // Dùng vòng lặp for để cộng các số lẻ < n
        for (int i = 1; i < n; i++) {
            if (i % 2 != 0) {
                tong += i;
            }
        }

        System.out.println("Tổng các số lẻ bé hơn " + n + " là: " + tong);
        sc.close();

	}

}
