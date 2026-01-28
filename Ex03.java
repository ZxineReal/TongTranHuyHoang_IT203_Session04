public class Ex03 {
    public static void main(String[] args) {
        String[] transactions = {
                "BK001-20/01",
                "BK005-21/01",
                "BK099-22/01"
        };
        long startSB = System.currentTimeMillis();

        StringBuilder report = new StringBuilder();
        report.append("--- BÁO CÁO MƯỢN SÁCH ---\n");
        report.append("Ngày tạo: 24/01/2026\n");

        for (String t : transactions) {
            report.append("Giao dịch: ").append(t).append("\n");
        }

        long endSB = System.currentTimeMillis();

        long startS = System.currentTimeMillis();

        String reportStr = "";
        reportStr += "--- BÁO CÁO MƯỢN SÁCH ---\n";
        reportStr += "Ngày tạo: 24/01/2026\n";

        for (String t : transactions) {
            reportStr += "Giao dịch: " + t + "\n";
        }

        long endS = System.currentTimeMillis();
        System.out.println(report.toString());
        System.out.println("Số thời gian thực thi đối với StringBuilder: "
                + (endSB - startSB));
        System.out.println("Số thời gian thực thi đối với String: "
                + (endS - startS));
    }
}
