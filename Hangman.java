
/*
 * File: Hangman.java
 * ------------------
 * This program will eventually play the Hangman game from
 * Assignment #4.
 */

import acm.graphics.*;
import acm.program.*;
import acm.util.*;

import java.awt.*;

public class Hangman extends ConsoleProgram {

	private HangmanLexicon wordList;
	private HangmanCanvas canvas; 

	// k helps me determine wether a letter has been repeated or not as its value changes from 0 to 1;
	private int k = 0;
	// number of correctly guessed letters;
	private int guessed = 0;
	


	public void run() {
        canvas.reset();
		runConsole();

	}

	//Main part of the game
	private void runConsole() {
		// chooses a word from a HangmanLexicon
		HangmanLexicon wordList = new HangmanLexicon();
		int wordcount = wordList.getWordCount() - 1;
		RandomGenerator rgen = RandomGenerator.getInstance();
		int wordnumber = rgen.nextInt(0, wordcount);
		String word = wordList.getWord(wordnumber);
		int wordsum = word.length();
		String lettersGuessedRight = "";
		String wordNow = wordNow(wordsum);

		//prints welcome text and word with only dashes
		println("Welcome to Hangman \n ");
		println("The word now looks like this: " + wordNow(wordsum));
		//shows the dashed word on the canvas 
		canvas.displayWord(wordNow(wordsum));
		int guessesLeft = 8;

		// Checks basically everything about guessed letters and prints out the appropriate word and text
		while (guessesLeft > 0 && guessed < wordsum) {
			String yourGuess = readLine("Your guess: ");
			// gets out of the while loop, if character is not a letter
			if (checkIfChar(yourGuess) == false) continue;
			// checks if a letter is character and also not repeated
			if (checkIfChar(yourGuess) == true && checkIfRepeated(yourGuess, lettersGuessedRight) == false)
				wordNow = checkIfCorrect(yourGuess, word, wordNow);
			if (k == 0) {
				println("There are no " + yourGuess.toUpperCase() + "'s in the word");
				canvas.noteIncorrectGuess(yourGuess.charAt(0));
				guessesLeft--;
				k = 0;
			}
			if (k != 0)
				println("That guess is correct");
			k = 0;
			println("The word now looks like this: " + wordNow);
			// updates the word on canvas
			canvas.displayWord(wordNow);
			println("You have " + guessesLeft + " guesses left");
			if (guessed == word.length()) {
				println("You won");
				break;

			}

		}
		if (guessesLeft == 0)
			{
			// prints the losing text
			println("You lose");
		    println ("The correct word was " + word);}

	}

	private String wordNow(int wordsum) {

		// creates the initial word using dashes
		String s = "";
		for (int i = 0; i <= (wordsum - 1); i++) {
			s = s + "-";
		}

		return s;
	}

	// checks if your guess is a letter
	private boolean checkIfChar(String yourGuess) {
		if (yourGuess.toUpperCase().charAt(0) >= 'A' && yourGuess.toUpperCase().charAt(0) <= 'Z')
			return true;
		else {println("Your guess was not a letter, please enter another letter");
		return false; }
	}

	// checks if a letter is repeated
	private boolean checkIfRepeated(String yourGuess, String lettersGuessedRight) {

		for (int i = 0; i < lettersGuessedRight.length(); i++) {
			if (yourGuess.toUpperCase().charAt(0) == lettersGuessedRight.toUpperCase().charAt(i)) {
				println("You already guessed that, enter another letter");
				return true;
			}

		}
		return false;

	}

	// checks if a guessed letter is correct or not
	private String checkIfCorrect(String yourGuess, String word, String wordNow) {
		String Now = "";
		for (int i = 0; i < word.length(); i++)

		{
			if (wordNow.charAt(i) != '-') {
				Now += wordNow.charAt(i);
				if (yourGuess.toUpperCase().charAt(0) == word.toUpperCase().charAt(i)) k = 1;
				
			} else if (yourGuess.toUpperCase().charAt(0) == word.toUpperCase().charAt(i)) {
				Now = Now + yourGuess.toUpperCase();
				k++;
				guessed++;
			} else {
				Now = Now + '-';

			}
			

		}
        
		return Now;
	}
	public void init() { 
		// in the end creates a new canvas
		canvas = new HangmanCanvas(); 
		add(canvas); 
		} 

}
