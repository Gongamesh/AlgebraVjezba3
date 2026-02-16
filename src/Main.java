import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try(Scanner input = new Scanner(System.in)) {
            System.out.println("Upisite recenicu.");
            String sentence = input.nextLine();
            String[] words = sentence.split(" ");
            String[] inverted = new String[words.length];
            int j = words.length-1;
            for (int i = 0; i< words.length; i++) {
                inverted[j] = words[i];
                j--;
            }
            String invertedSentence = String.join(" ", inverted);
            System.out.println(invertedSentence);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Error: "+ e);
        }
    }
}
