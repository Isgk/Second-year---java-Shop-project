package FinalProject;

import java.util.Scanner;

public  class UserImputManger {

	Scanner  scni = new Scanner(System.in);

	public  void promtUser(String promt){
		System.out.println(promt + " :"); 
	}

	// get user imput string
	public  String getUserString(String promt) {
		String tempUser;
		promtUser(promt);	
		tempUser = scni.nextLine();
		return tempUser;
	}

	// get user imput int
	public  int getUserInt(String promt) {
		int tempUser;
		promtUser(promt);
		tempUser = scni.nextInt();
		scni.nextLine();
		return tempUser;
	}

	// get user imput int
	public  double getUserdouble(String promt) {
		double tempUser;
		promtUser(promt);
		tempUser = scni.nextInt();
		scni.nextLine();
		return tempUser;
	}

	public String getSpecificUserString(String prompt, String s1 , String s2) {
		String tempUser;
		promtUser(prompt);	
		tempUser = scni.nextLine();
		while(!tempUser.toLowerCase().equals(s1) && !tempUser.toLowerCase().equals(s2)) {
			promtUser(prompt);	
			tempUser = scni.nextLine();
		}
		return tempUser;
	}

}
