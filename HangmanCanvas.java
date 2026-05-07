
/*
 * File: HangmanCanvas.java
 * ------------------------
 * This file keeps track of the Hangman display.
 */

import java.awt.Font;

import acm.graphics.*;

public class HangmanCanvas extends GCanvas {

	/** Resets the display so that only the scaffold appears */
	public void reset() {

		
		drawScaffold1();
		
		drawScaffold2();
		
		drawScaffold3();
		
	}

	// draws scaffold
	private void drawScaffold1() {
		double scaffoldX = getWidth() / 2 - BEAM_LENGTH;
		double scaffoldY = getHeight() / 2 + someNumber;
		GLine scaffold = new GLine(scaffoldX, scaffoldY, scaffoldX, scaffoldY - SCAFFOLD_HEIGHT);
		add(scaffold);
	}

	// draws beam
	private void drawScaffold2() {

		double beamX = getWidth() / 2 - BEAM_LENGTH;
		double beamY = getHeight() / 2 + someNumber - SCAFFOLD_HEIGHT;
		GLine beam = new GLine(beamX, beamY, getWidth() / 2, beamY);
		add(beam);

	}
    // draws rope
	private void drawScaffold3() {
		double ropeX = getWidth() / 2;
		double ropeY = getHeight() / 2 + someNumber - SCAFFOLD_HEIGHT;
		GLine rope = new GLine(ropeX, ropeY, ropeX, ropeY + ROPE_LENGTH);
		add(rope);
		}
	

	/**
	 * Updates the word on the screen to correspond to the current state of the
	 * game. The argument string shows what letters have been guessed so far;
	 * unguessed letters are indicated by hyphens.
	 */
	public void displayWord(String word) {
		double wordX = getWidth() / 2 - BEAM_LENGTH;
		double wordY = getHeight()/2 + 190;
		GLabel wordd = new GLabel (word);
		if(getElementAt(wordX,wordY)!=null) {
			remove(getElementAt(wordX,wordY)); }
		wordd.setFont(new Font("Arial", Font.BOLD, 29));
		
		add (wordd, wordX, wordY);
		}
		
		
	

	/**
	 * Updates the display to correspond to an incorrect guess by the user. Calling
	 * this method causes the next body part to appear on the scaffold and adds the
	 * letter to the list of incorrect guesses that appears at the bottom of the
	 * window.
	 */
	public void noteIncorrectGuess(char letter) {
		
		drawBodyPart();
		drawIncorrectLetters(letter);
		
	}
	// checks how many guesses you have left and draws another body part accordingly
	private void drawBodyPart () {
		guessesLeft --;
		if (guessesLeft == 7) drawHead(); 
		if (guessesLeft == 6) drawBody();
		if (guessesLeft == 5) drawLeftHand();
		if (guessesLeft == 4) drawRightHand();
		if (guessesLeft == 3) drawLeftLeg();
		if (guessesLeft == 2) drawRightLeg();
		if (guessesLeft == 1) drawLeftFoot();
		if (guessesLeft == 0) drawRightFoot();
		
	}
	// draws already guessed incorrect letters 
	private void drawIncorrectLetters(char letter) {
		//checks if incorrect letter is already dispayed so it doesn't write another time
		if (! incLetter.contains(String.valueOf(letter)))  
		 { incLetter += letter;
		GLabel incorrect = new GLabel(incLetter.toUpperCase());
		incorrect.setFont(new Font("Arial", Font.BOLD, 19));
		double startingInccorectHeight = getHeight() - 15;
		add(incorrect, 70, startingInccorectHeight);
		 }
		else return;
		
	}
	// draws head
	private void drawHead () {
		double headX =  getWidth() / 2 - HEAD_RADIUS;
		double headY = getHeight() / 2 + someNumber - SCAFFOLD_HEIGHT + ROPE_LENGTH;
		GOval head = new GOval (HEAD_RADIUS * 2, HEAD_RADIUS * 2);
		add (head, headX, headY);
	}

	//draws body
	private void drawBody() {
		 double bodyX = getWidth() / 2;
		 double bodyY = getHeight() / 2 + someNumber - SCAFFOLD_HEIGHT + ROPE_LENGTH + HEAD_RADIUS * 2;
		 GLine body = new GLine (bodyX, bodyY, bodyX, bodyY + BODY_LENGTH);
		 add (body);
		
	}
	// draws left hand
	private void drawLeftHand() {
		double handX = getWidth() / 2;
		double handY = getHeight() / 2 + someNumber - SCAFFOLD_HEIGHT + ROPE_LENGTH + HEAD_RADIUS * 2 + ARM_OFFSET_FROM_HEAD;
		GLine leftHand = new GLine (handX, handY, handX - UPPER_ARM_LENGTH, handY);
		GLine leftHand2 = new GLine (handX - UPPER_ARM_LENGTH, handY , handX - UPPER_ARM_LENGTH, handY + LOWER_ARM_LENGTH );
		add (leftHand);
		add (leftHand2);
		
	}
	//draws right hand
	private void drawRightHand() {
		double handX = getWidth() / 2;
		double handY = getHeight() / 2 + someNumber - SCAFFOLD_HEIGHT + ROPE_LENGTH + HEAD_RADIUS * 2 + ARM_OFFSET_FROM_HEAD;
		GLine rightHand = new GLine (handX, handY, handX + UPPER_ARM_LENGTH, handY);
		GLine rightHand2 = new GLine (handX + UPPER_ARM_LENGTH, handY , handX + UPPER_ARM_LENGTH, handY + LOWER_ARM_LENGTH );
		add (rightHand);
		add (rightHand2);		
	}
	// draws left leg
	private void drawLeftLeg() {
		double legY = getHeight() / 2 + someNumber - SCAFFOLD_HEIGHT + ROPE_LENGTH + HEAD_RADIUS * 2 + BODY_LENGTH;
		double legX = getWidth() / 2;
		GLine leftLeg = new GLine (legX, legY, legX - HIP_WIDTH, legY);
		GLine leftLeg2 = new GLine (legX - HIP_WIDTH , legY, legX - HIP_WIDTH, legY + LEG_LENGTH);
		add (leftLeg);
		add (leftLeg2);
	}
	//draws right leg
	private void drawRightLeg() {
		double legY = getHeight() / 2 + someNumber - SCAFFOLD_HEIGHT + ROPE_LENGTH + HEAD_RADIUS * 2 + BODY_LENGTH;
		double legX = getWidth() / 2;
		GLine rightLeg = new GLine (legX, legY, legX + HIP_WIDTH, legY);
		GLine rightLeg2 = new GLine (legX + HIP_WIDTH , legY, legX + HIP_WIDTH, legY + LEG_LENGTH);
		add (rightLeg);
		add (rightLeg2);	
	}
	//draws left foot
	private void drawLeftFoot() { 
		double footX = getWidth() / 2 - HIP_WIDTH;
		double footY = getHeight() / 2 + someNumber - SCAFFOLD_HEIGHT + ROPE_LENGTH + HEAD_RADIUS * 2 + BODY_LENGTH + LEG_LENGTH;
		GLine leftFoot = new GLine (footX, footY, footX - FOOT_LENGTH, footY);
		add (leftFoot);
	}
	//draws right foot
	private void drawRightFoot() {
		double footX = getWidth() / 2 + HIP_WIDTH;
		double footY = getHeight() / 2 + someNumber - SCAFFOLD_HEIGHT + ROPE_LENGTH + HEAD_RADIUS * 2 + BODY_LENGTH + LEG_LENGTH;
		GLine rightFoot = new GLine (footX, footY, footX + FOOT_LENGTH, footY);
		add (rightFoot);
	
	}
	/* Constants for the simple version of the picture (in pixels) */
	private static final int SCAFFOLD_HEIGHT = 360;
	private static final int BEAM_LENGTH = 144;
	private static final int ROPE_LENGTH = 18;
	private static final int HEAD_RADIUS = 36;
	private static final int BODY_LENGTH = 144;
	private static final int ARM_OFFSET_FROM_HEAD = 28;
	private static final int UPPER_ARM_LENGTH = 72;
	private static final int LOWER_ARM_LENGTH = 44;
	private static final int HIP_WIDTH = 36;
	private static final int LEG_LENGTH = 108;
	private static final int FOOT_LENGTH = 28;
	private String incLetter = "";
	private int someNumber = 150;
	private int guessesLeft = 8;
	

}
