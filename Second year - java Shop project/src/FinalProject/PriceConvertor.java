package FinalProject;

public class PriceConvertor {
	
	//Fixed dollar rate
	static final double dollarRate = 4.0;
	
	//price : shekle
	public static double shekelToDollar(double price) {	
		return (price/dollarRate); // dollar
	}
	
	// price : dollar
	public static double dollarlToShekel(double price) {	
		return (price*dollarRate); //shekle
	}

}
