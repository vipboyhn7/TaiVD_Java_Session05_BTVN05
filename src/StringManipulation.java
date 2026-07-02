import java.util.Scanner;

public class StringManipulation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = "";
        while (true) {
            System.out.println("\n************************ MENU ************************");
            System.out.println("1. Nhập chuỗi");
            System.out.println("2. Đếm số ký tự thường, hoa, số, đặc biệt");
            System.out.println("3. Đảo ngược chuỗi");
            System.out.println("4. Kiểm tra Palindrome");
            System.out.println("5. Chuẩn hóa chuỗi(Xóa khoảng trắng dư thừa, viết hoa chữ cái đầu");
            System.out.println("6. Thoát");
            System.out.println("********************************************************");

            int choice = HelperValidate.validNumber(sc, "Lựa chọn của bạn: ");
            switch (choice) {
                case 1 -> {
                    System.out.println("bạn chọn chương trình 1");
                    str = FunctionString.enterString();
                }
                case 2 -> {
                    System.out.println("bạn chọn chương trình 2");
                    FunctionString.countCharacters(str);
                }
                case 3 -> {
                    System.out.println("bạn chọn chương trình 3");
                    FunctionString.reverseString(str);
                }
                case 4 -> {
                    System.out.println("bạn chọn chương trình 4");
                    FunctionString.checkPalindrome(str);
                }
                case 5 -> {
                    System.out.println("bạn chọn chương trình 5");
                    FunctionString.normalizeString(str);
                }
                case 6 -> {
                    System.out.println("bạn chọn chương trình 6");
                    System.out.println("Bạn đã thoát chương trình!!!");
                    System.exit(0);
                }

                default -> {
                    System.out.println("Vui lòng chọn chương trình từ 1-6");
                }
            }
        }
    }
}
