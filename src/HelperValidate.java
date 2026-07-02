import java.util.Scanner;

public class HelperValidate {
    public static int validNumber(Scanner sc, String mess) {
        while (true) {
            System.out.print(mess);
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Lỗi: Chỉ được nhập số nguyên!!");
            }
        }
    }

    public static String validString(Scanner sc, String mess) {
        while (true) {
            System.out.print(mess);
            String str = sc.nextLine();
            if (!str.isEmpty()) {
                return str;
            }
            System.out.println("Lỗi: Không được để trống!");
        }
    }

}
