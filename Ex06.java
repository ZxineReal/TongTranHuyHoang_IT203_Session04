import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Ex06 {
    public static void main(String[] args) {
        String review = "Cuốn sách này rất tệ, nội dung thật là ngu ngốc và không đáng đọc.";
        String[] blacklist = {"tệ", "ngu ngốc", "không đáng"};

        String patternStr = String.join("|", blacklist);

        Pattern pattern = Pattern.compile("(?i)" + patternStr);
        Matcher matcher = pattern.matcher(review);

        StringBuffer filteredReview = new StringBuffer();

        while (matcher.find()) {
            String badWord = matcher.group();
            String stars = maskWord(badWord);
            matcher.appendReplacement(filteredReview, stars);
        }
        matcher.appendTail(filteredReview);

        String result = filteredReview.toString();

        if (result.length() > 200) {
            int cutIndex = result.lastIndexOf(" ", 200);
            if (cutIndex == -1) {
                cutIndex = 200;
            }

            StringBuilder shortReview = new StringBuilder();
            shortReview.append(result.substring(0, cutIndex));
            shortReview.append("...");

            result = shortReview.toString();
        }

        System.out.println("Review sau khi xử lý: " + result);
    }
    public static String maskWord(String word) {
        StringBuilder stars = new StringBuilder();
        for (int i = 0; i < word.length(); i++) {
            stars.append("*");
        }
        return stars.toString();
    }
}
