package vn.edu.rikkei.session06.ex01;

import java.util.Locale;
import java.util.Scanner;

public class SearchQueryKeywordStandardization {
    private static final String BORDER = "+-------------------------------------------------------------+";
    private static final String SEPARATOR = "|-------------------------------------------------------------|";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- HỆ THỐNG LÀM SẠCH TỪ KHÓA TRUY VẤN ---");
        System.out.print("Nhập chuỗi truy vấn thô: ");
        String rawQuery = scanner.nextLine();

        String cleanedQuery = rawQuery.replaceAll("[^a-zA-Z0-9\\s]", " ")
                .toLowerCase(Locale.ROOT)
                .trim();

        String[] words;
        if (cleanedQuery.isEmpty()) {
            words = new String[0];
        } else {
            words = cleanedQuery.split("\\s+");
        }

        System.out.println();
        System.out.println(BORDER);
        printRow("              KẾT QUẢ LÀM SẠCH TỪ KHÓA SEO");
        System.out.println(BORDER);
        printRow("Chuỗi truy vấn gốc: [" + createPreview(rawQuery, 36) + "]");
        printRow("Chuỗi sau làm sạch: [" + createPreview(cleanedQuery, 36) + "]");
        printRow("Số từ khóa hợp lệ:  " + words.length + " từ khóa");
        System.out.println(SEPARATOR);

        if (words.length == 0) {
            printRow("Không tìm thấy từ khóa hợp lệ.");
        } else {
            for (int index = 0; index < words.length; index++) {
                printRow(String.format("[%d] %-20s (%d ký tự)",
                        index + 1, words[index], words[index].length()));
            }
        }
        System.out.println(BORDER);
    }

    private static String createPreview(String text, int maximumLength) {
        if (text.length() <= maximumLength) {
            return text;
        }
        return text.substring(0, maximumLength - 3) + "...";
    }

    private static void printRow(String content) {
        System.out.printf("| %-59s |%n", content);
    }
}
