package NumberGuessGame;
import java.util.Random;

public class GuessGame {
  private int secretNumber;
  public int attempts;
  private boolean isGameOver;

  Random random = new Random();


  public GuessGame(){
    isGameOver = false;
    attempts = 0;
    secretNumber = random.nextInt(100 ) + 1;
}
  public String checkGuess(int guess){

    attempts++;

    if(guess == secretNumber) {
      isGameOver = true;
      return "CORRECT";
    }
    if(guess > secretNumber) return "LOWER";
    if(guess < secretNumber) return "HIGHER";

    return "";
    
  }
	
  public boolean gameOver(){
    return isGameOver;
  }
}
