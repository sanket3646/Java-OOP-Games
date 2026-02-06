package NumberGuessGame;
import java.util.Scanner;

public class Main {
  
  public static void main(String args[]){
    GuessGame guessGame = new GuessGame();
    try (Scanner sc = new Scanner(System.in)) {
      do{
          System.out.println("Enter your guess : ");
          int guess = sc.nextInt();
          String guessResult = guessGame.checkGuess(guess);
          System.out.println(guessResult);
      }while(!guessGame.gameOver());
  
    }
		

    System.out.println("You win bro! \nAttempts : " + guessGame.attempts);
}
}