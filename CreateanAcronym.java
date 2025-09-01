
package lec7home;
import java.util.Scanner;
public class CreateanAcronym {
 public static String createAcronym(String phrase){
     String[] words = phrase.split(" ");
     StringBuilder acronym = new StringBuilder();
     
     for(String word : words){
         if(!word.isEmpty()){
                acronym.append(Character.toUpperCase(word.charAt(0)));
             
         }
     }
 return acronym.toString();
 
 } 
public static void main(String[]args){
    Scanner scanner =  new Scanner(System.in);
    System.out.print("Enter a phrase:");
    String phrase = scanner.nextLine();
    String acronym = createAcronym(phrase);
    System.out.println("Acronym" +acronym);
    scanner.close();

}
}
