import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Ex04 {
    public static void main(String[] args) {
        String cardId = "TV202312345";
        Pattern p;
        Matcher m;

        p=Pattern.compile("^[A-Z]{2}\\d{4}\\d{5}$");
        m = p.matcher(cardId);
        if (m.find()){
            System.out.println("Mã thẻ hợp lệ");
        } else {
            p = Pattern.compile("^[A-Z]{2}");
            m = p.matcher(cardId);
            if (!m.find()) {
                System.out.println("Thiếu hoặc sai tiền tố");
                return;
            }

            p = Pattern.compile("^[A-Z]{2}\\d{4}");
            m = p.matcher(cardId);
            if (!m.find()) {
                System.out.println("Năm không hợp lệ");
                return;
            }

            p = Pattern.compile("^.{6}\\d{5}$");
            m = p.matcher(cardId);
            if (!m.find()) {
                System.out.println("Phần số cuối phải gồm 5 chữ số");
                return;
            }

            System.out.println("Mã thẻ không đúng định dạng");
        }
    }
}
