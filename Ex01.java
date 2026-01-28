import java.util.Scanner;
import java.util.StringTokenizer;

public class Ex01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập vào tên sách:");
        String title = sc.nextLine();
        System.out.println("Nhập vào tác giả:");
        String author = sc.nextLine();
        System.out.println("Nhập vào thể loại:");
        String type = sc.nextLine();

        String resultTitle = "";
        String resultAuthor = "";
        String resultType = "";

        StringTokenizer title_st = new StringTokenizer(title, " ");
        while (title_st.hasMoreTokens()) {
            String word = title_st.nextToken();
            word = word.toUpperCase();
            resultTitle += word + " ";
        }

        StringTokenizer author_st = new StringTokenizer(author, " ");
        System.out.println(author_st);
        while (author_st.hasMoreTokens()) {
            String word = author_st.nextToken();
            word = word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase();
            resultAuthor += word + " ";
        }

        StringTokenizer type_st = new StringTokenizer(type, " ");
        System.out.println(type_st);
        while (type_st.hasMoreTokens()) {
            String word = type_st.nextToken();
            word = word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase();
            resultType += word + " ";
        }

        System.out.println("[ " + resultTitle+"] - Tác giả: "+resultAuthor+" - Thể loại: " + resultType);
    }
}
