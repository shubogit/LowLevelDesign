package ATM;

import ATM.ATMStates.ATMStates;
import ATM.ATMStates.IdealState;

public class ATM {
	private static ATM atmObject = new ATM();

	ATMStates currentSate;
	
		int numberOf2Knotes;
	  int numberOf500notes;
		int numberOf100notes;
	  private int atmBalance;



	public static ATM getATMObject() {
		atmObject.setCurrentSate(new IdealState());
		return atmObject;
	}
	public int getAtmBalance() {
			return atmBalance;
		}

		public void setAtmBalance(int atmBalance) {
			this.atmBalance = atmBalance;
		}

	public void setATMBalance(int atmBalance, int numberOf100notes, int numberOf500notes, int numberOf2Knotes) {
		this.atmBalance = atmBalance;
		this.numberOf100notes = numberOf100notes;
		this.numberOf500notes = numberOf500notes;
		this.numberOf2Knotes = numberOf2Knotes;
	}

	public void printCurrentATMStatus() {
		System.out.println("Balnce "+atmBalance);
		System.out.println("2Knotes "+numberOf2Knotes);
		System.out.println("500notes "+numberOf500notes);
		System.out.println("100notes "+numberOf100notes);
	}

	public void deductATMBalance(int ammount) {
		atmBalance = atmBalance-ammount;
	}

	public void deduct2KNotes(int number) {
		numberOf2Knotes = numberOf2Knotes-number;
	}

	public void deduct100Notes(int number) {
		numberOf100notes = numberOf100notes-number;
	}

	public void deduct500Notes(int number) {
		numberOf500notes = numberOf500notes-number;
	}


	public int getNumberOf2Knotes() {
		return numberOf2Knotes;
	}

	public void setNumberOf2Knotes(int numberOf2Knotes) {
		this.numberOf2Knotes = numberOf2Knotes;
	}

	public int getNumberOf500notes() {
		return numberOf500notes;
	}

	public void setNumberOf500notes(int numberOf500notes) {
		this.numberOf500notes = numberOf500notes;
	}

	public int getNumberOf100notes() {
		return numberOf100notes;
	}

	public void setNumberOf100notes(int numberOf100notes) {
		this.numberOf100notes = numberOf100notes;
	}


	public ATM getAtmObject() {
		return atmObject;
	}

	public void setAtmObject(ATM atmObject) {
		this.atmObject = atmObject;
	}

	public ATMStates getCurrentSate() {
		return currentSate;
	}

	public void setCurrentSate(ATMStates currentSate) {
		this.currentSate = currentSate;
	}


}
