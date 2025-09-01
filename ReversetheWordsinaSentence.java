
package lec7home;
import java.util.Scanner;

public class ReversetheWordsinaSentence {
   public static void main(String[] args){
       Scanner sc = new Scanner(System.in);
       System.out.print("Enter a Sentence:");
       String Sentence = sc.nextLine();
       String[]words = Sentence.split(" ");
       StringBuilder reversed = new StringBuilder();
       for(int i = words.length - 1; i >= 0; i--){
          reversed.append(words[i]);
           if(i!=0){
             reversed.append("");   
          } 
       }
   System.out.println(" reversed  Sentence:"+ reversed.toString());
           } 
}
