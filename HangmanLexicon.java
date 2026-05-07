/*
 * File: HangmanLexicon.java
 * -------------------------
 * This file contains a stub implementation of the HangmanLexicon
 * class that you will reimplement for Part III of the assignment.
 */

import acm.util.*;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

public class HangmanLexicon {

	ArrayList<String> wordList = new ArrayList<String>();


	public HangmanLexicon() {

		String New = "";
		try {
			BufferedReader Words = new BufferedReader(new FileReader("HangmanLexicon.txt"));
			while (New != null) {
				New = Words.readLine();
				wordList.add(New);
			}
			Words.close();
		} catch (IOException ex) {
			throw new ErrorException(ex);
		}
	}
/** Returns the number of words in the lexicon. */
	public int getWordCount() {
		return wordList.size();
	}

/** Returns the word at the specified index. */
	public String getWord(int index) {

		return wordList.get(index);
	}
}