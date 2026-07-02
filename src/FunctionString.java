import java.util.Scanner;

public class FunctionString {
    static Scanner sc = new Scanner(System.in);

    public static String enterString() {
        String str = HelperValidate.validString(sc, "Mời nhập chuỗi: ");
        System.out.println("Chuỗi sau khi nhập: " + str);
        return str;
    }

    public static void countCharacters(String str) {
        if (str.isEmpty()) {
            System.out.println("Chuỗi đang rỗng!!!");
            return;
        }

        int lower = 0;
        int upper = 0;
        int digit = 0;
        int special = 0;

        for (char ch : str.toCharArray()) {
            if (Character.isLowerCase(ch)) {
                lower++;
            } else if (Character.isUpperCase(ch)) {
                upper++;
            } else if (Character.isDigit(ch)) {
                digit++;
            } else {
                special++;
            }
        }

        System.out.println("chuỗi ký tự gốc: " + str);
        System.out.println("Số ký tự thường là: " + lower);
        System.out.println("Số ký tự hoa là: " + upper);
        System.out.println("Số ký tự chữ số là: " + digit);
        System.out.println("Số ký tự đặc biệt: " + special);
    }

    public static void reverseString(String str) {
        if (str.isEmpty()) {
            System.out.println("Vui lòng nhập chuỗi trước!");
            return;
        }

        StringBuilder strReverse = new StringBuilder();

        for (int i = str.length() - 1; i >= 0; i--) {
            strReverse.append(str.charAt(i));
        }

        System.out.println("Chuỗi gốc: " + str);
        System.out.println("Chuỗi đảo ngược: " + strReverse);


    }

    public static void checkPalindrome(String str) {
        if (str.isEmpty()) {
            System.out.println("Vui lòng nhập chuỗi trước!");
            return;
        }

        StringBuilder strReverse = new StringBuilder();

        for (int i = str.length() - 1; i >= 0; i--) {
            strReverse.append(str.charAt(i));
        }

        if (str.equals(strReverse.toString())) {
            System.out.println("Đây là chuỗi Palindrome");
        } else {
            System.out.println("Đây không phải chuỗi Palindrome");
        }

    }

    public static void normalizeString(String str) {
        if (str.isEmpty()) {
            System.out.println("Vui lòng nhập chuỗi trước!");
            return;
        }

        String[] arrStr = str.trim().split("\\s+");
        StringBuilder result = new StringBuilder();

        for (String s : arrStr) {
            String formatStr = Character.toUpperCase(s.charAt(0)) + s.substring(1).toLowerCase();
            result.append(formatStr).append(" ");
        }

        String resultStr = result.toString().trim();

        System.out.println("Chuỗi gốc: " + str);
        System.out.println("Chuỗi sau khi chuẩn hóa: " + resultStr);

    }
}