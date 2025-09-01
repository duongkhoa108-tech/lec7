
package lec7home;

import java.util.Scanner;
public class FindtheLongestWordinaSentence {
    public static String findLongestWord(String sentence){
        String[]words = sentence.split("");
        String longest = "";
        for(String word : words){
            if(word. length() > longest. length()){
            longest = word;
        }
        }
    return longest;
    }
public static void main(String[]args){
    Scanner scanner = new Scanner(System.in);
  System.out.print("Enter a Sentence:");
  String sentence = scanner.nextLine();
  String LongestWord = findLongestWord(sentence);
  System.out.println("The Longest word is:"+LongestWord);
scanner.close();
}
}
