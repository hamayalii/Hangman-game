import java.util.Random;
import java.util.Scanner;

public class Main{

    static Random random = new Random();

    static String[] words = {"APPLE", "BANANA", "JAVA", "COMPUTER", "KURDISTAN", "KEYBOARD"};
    static String word = words[random.nextInt(words.length)];
    static char[] hiddenWord = new char[word.length()];
    static Scanner scanner = new Scanner(System.in);


    public static void main(String[] args) {

        int lives = 6;

        initializeWord();

        System.out.println("You have 6 lives to go..");

        while (true) {

            if(lives == 0){
                System.out.println("Sorry you run out of attempts!");
                break;
            }

            boolean isWon = true;
            boolean correctGuess = false;

            printWord();

            System.out.print("Enter a guess(one letter required)!: ");
            char guess = scanner.next().toUpperCase().charAt(0);

            for(int i = 0 ; i < word.length() ; i++){

                if(word.charAt(i) == guess){
                    hiddenWord[i] = guess;
                    correctGuess = true;
                }
            }
            if(!correctGuess){
                lives--;
                System.out.println("Wrong! Lives left: " + lives);
            }

            for(char c : hiddenWord){
                if(c == '-') {
                    isWon = false;
                    break;
                }
            }
            if (isWon){
                printWord();
                System.out.println("You won the game!, The word was: "+ word);
                break;
            }

        }
    }
    static void initializeWord(){
        for(int i = 0 ; i < word.length() ; i++){
            hiddenWord[i] = '-';
        }
    }
    static void printWord(){
        for (char c : hiddenWord){
            System.out.print(c + " ");
        }
        System.out.println();
    }
}
