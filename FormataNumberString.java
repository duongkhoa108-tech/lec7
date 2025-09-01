
package lec7home;
import java.util.Scanner;

public class FormataNumberString {
    public static String formatWithCommas(String number){
        StringBuilder sb = new StringBuilder(number);
        int len = sb.length();
        for(int i = len -3;i>0;i-=3){
            sb.insert(i,",");
        }
    return sb.toString();
    
    }
public static void main(String[]args){
    Scanner scanner = new Scanner(System.in);
    System.out.print("Enter number  String:");
    String number = scanner.nextLine();
    String formatted = formatWithCommas(number);
    System.out.println("Formatnumber:"+formatted );
}
}
