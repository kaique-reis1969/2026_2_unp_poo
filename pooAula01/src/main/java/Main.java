import java.util.Scanner;

public class Main{
   public static void main( String[] args){
       System.out.println( "Hello World");

       String message = "uma mensagem qualquer";
       Integer age = 10;
       Float littlenNumber = 10.0f;
       Double bigNumber = 10.0d;

       System.out.println("age: " + age.toString());

       Scanner scanner = new Scanner(System.in);
       System.out.println("insira uma mensagem: ");
       message = scanner.next();
       System.out.println("Message:" + message);

   }
}

