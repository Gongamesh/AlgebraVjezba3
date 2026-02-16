import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try(Scanner input = new Scanner(System.in)) {
            System.out.println("Upisite recenicu.");
            String sentence = input.nextLine();
            int letter = 0;
            int digit = 0;
            for (int i = 0; i < sentence.length(); i++) {
                char character = sentence.charAt(i);
                if(Character.isDigit(character)) {
                    digit++;
                } else if(Character.isLetter(character)) {
                    letter++;
                }
            }
            int rest = sentence.length()-letter-digit;
            System.out.println("Slova: "+letter +" \n" + "Brojeva: " +digit + "\n" + "Ostali zankovi: " +rest);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Error: "+ e);
        }
    }
}
