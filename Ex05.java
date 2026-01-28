import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Ex05 {
    public static void main(String[] args) {
        String[] logs = {
                "2025-05-21 | User: nva | Action: BORROW | BookID: BK12345",
                "2025-06-20 | User: nvb | Action: BORROW | BookID: BK23456",
                "2025-06-21 | User: nvc | Action: RETURN | BookID: BK34567"
        };
        Pattern p;
        p = Pattern.compile("(\\d{4}-\\d{2}-\\d{2}) \\| User: (\\w+) \\| Action: (BORROW|RETURN) \\| BookID: (\\w+)");
        int borrowCount = 0;
        int returnCount = 0;
        for (int i = 0; i < logs.length; i++) {
            Matcher matcher = p.matcher(logs[i]);
            if (matcher.find()) {
                String date = matcher.group(1);
                String user = matcher.group(2);
                String action = matcher.group(3);
                String bookId = matcher.group(4);

                System.out.println("Ngày: " + date);
                System.out.println("Người dùng: " + user);
                System.out.println("Hành động: " + action);
                System.out.println("Mã sách: " + bookId);
                System.out.println();

                if (action.equals("BORROW")) {
                    borrowCount++;
                } else if (action.equals("RETURN")) {
                    returnCount++;
                }
            }
        }
        System.out.println("Tổng số lượt BORROW: " + borrowCount);
        System.out.println("Tổng số lượt RETURN: " + returnCount);
    }
}
