package lec7home;

public class LongestCommonSubstring {
    public static String findLongestCommonSubstring(String str1, String str2) {
       
        String shorter = str1.length() < str2.length() ? str1 : str2;
        String longer = str1.length() < str2.length() ? str2 : str1;

        String longest = "";

        
        for (int i = 0; i < shorter.length(); i++) {
            for (int j = i + 1; j <= shorter.length(); j++) {
                String sub = shorter.substring(i, j);

               
                if (longer.contains(sub) && sub.length() > longest.length()) {
                    longest = sub;
                }
            }
        }

        return longest;
    }

    public static void main(String[] args) {
        String s1 = "ABCDEF";
        String s2 = "XBCYDEFZ";

        String result = findLongestCommonSubstring(s1, s2);
        System.out.println("Longest Common Substring: " + result);
    }
}
