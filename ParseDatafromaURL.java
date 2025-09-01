
package lec7home;
import java.util.Scanner;

public class ParseDatafromaURL {
  public static void main(String[]args){ 
  Scanner scanner = new Scanner(System.in);
  System.out.print("Enter url:");
  String url = scanner. nextLine();
  
  int protocolEnd = url.indexOf("://");
  String protocol = url.substring(0,protocolEnd);
  
  int domainStar = protocolEnd +3;
  
  int domainEnd = url.indexOf("://");
  String domain;
  String path;
  if(domainEnd!= -1){
      domain = url.substring(domainStar,domainEnd);
      path =url.substring(domainEnd);
  }else{
        domain = url.substring(domainStart);
      path ="/";
          }
System.out.println("Protocol:"+protocol);
System.out.println("Domain:"+domain);
System.out.println("Path:"+path);
  scanner.close();
  }
}