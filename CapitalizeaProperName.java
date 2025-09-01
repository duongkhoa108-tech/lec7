
package lec7home;
import java.util.Scanner;
public class CapitalizeaProperName {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter fullname:");
       String name = sc .nextLine();
        name = name.trim();
       String[]words = name.split("\\s+");
        StringBuilder normalized = new StringBuilder();
        for(String word:words){
            if(word.length()>0){
            String properWord = word.substring(0, 1).toUpperCase() 
                  + word.substring(1).toLowerCase();
            normalized.append(properWord).append(" ");
            }
        }
    
   System.out.println("Normalized name: " + normalized.toString().trim());
    }
}
