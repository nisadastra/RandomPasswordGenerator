import java.util.Scanner;
import java.security.SecureRandom;

public class password{
    private static final String UPPERCASE = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final String LOWERCASE = "abcdefghijklmnopqrstuvwxyz";
    private static final String DIGITS    = "0123456789";
    private static final String SYMBOLS  = "!@#$%^&*()-_=+[]{};:,.<>?";
    public static void main(String[] args){
       int length; 
       Scanner input=new Scanner(System.in);
       do {
       System.out.println("enter password length: ");
       length= input.nextInt();
       input.nextLine();
       } while (!readLength(length));
      
    boolean upper = askYesNo(input, "is it included uppercase letter? (y/n): ");
    boolean lower = askYesNo(input, "is it included lowercase letter? (y/n): ");
    boolean digit = askYesNo(input, "is it included digits? (y/n): ");
    boolean symbol = askYesNo(input, "is it included sembols? (y/n): ");
    String pool = buildpool(upper, lower, digit, symbol); 
    System.out.println(randomPassword(pool, length));
    input.close();
} 
    private static boolean readLength(int length){
        if(length>=8)
            return true;
        else
           System.out.println("please enter again: (password length must be min 8) ");
           return false;
    }
    
   private static boolean askYesNo(Scanner sc, String prompt) {
    while (true) {
        System.out.print(prompt);
        String input = sc.nextLine().trim().toLowerCase();
        if (input.equals("y")) {
            return true;
        }
        if (input.equals("n")) {
            return false;
        }
        System.out.println("Invalid choice. Please enter 'y' or 'n'.");
    }
}
    private static String buildpool(boolean upper,boolean lower, boolean digit, boolean symbol){
        String pool="";
        if (upper)
            pool=pool+ UPPERCASE;
        if (lower)
            pool=pool+ LOWERCASE;
        if(digit)
            pool=pool+ DIGITS;
        if(symbol)
            pool=pool+ SYMBOLS;
        if(pool.isEmpty())
            pool=UPPERCASE+LOWERCASE+DIGITS+SYMBOLS;
        return pool;  
    }
    private static String randomPassword(String pool,int length){
        SecureRandom random = new SecureRandom();
        String password = "";
        for (int i = 0; i < length; i++) {
            int randomIndex = random.nextInt(pool.length());
            password = password + pool.charAt(randomIndex);
        }
        return password;

    }
}

