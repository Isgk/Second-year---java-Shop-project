package FinalProject;

import java.util.Scanner;

public abstract class MenuTemplate {

	protected boolean isOn = true;
	protected int userInputInt;
	protected String userInputChar;
	protected UserImputManger inputManger = new UserImputManger();

	//Function to load Menu
	public void loadMenu(){	
		while(isOn) {
			printMenu();
			makeSelection(takeInputsMenu());
		}
		goodBye();			
	} 


	abstract void printMenu();
	abstract void goodBye();
	abstract void makeSelection(String selction);
	abstract String takeInputsMenu();


}
