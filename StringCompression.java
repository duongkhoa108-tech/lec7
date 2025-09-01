package lec7home;

import java.util.Scanner;

public class StringCompression {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);  
        System.out.print("Enter the string to compress: ");
        String input = sc.nextLine();          
        String output = compress(input);
        System.out.println("Input: " + input);
        System.out.println("Output: " + output);
    }

    public static String compress(String str) {
        if (str == null || str.isEmpty()) {
            return "";
        }

        StringBuilder sb = new StringBuilder();
        int count = 1;

        for (int i = 1; i < str.length(); i++) {
            if (str.charAt(i) == str.charAt(i - 1)) {
                count++;
            } else {
                sb.append(str.charAt(i - 1)).append(count);
                count = 1;
            }
        }

        sb.append(str.charAt(str.length() - 1)).append(count);
        return sb.toString();
    }
}
