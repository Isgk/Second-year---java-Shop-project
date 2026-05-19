package shopProducts;
import java.io.Serializable;
import java.util.*;

public class SoldToWholesalers extends Product  implements Serializable {

	//constructor
	public SoldToWholesalers(String productname, int costPrice, int sellingPrice, int stock,int weight) {
		super(productname, costPrice, sellingPrice, stock,weight);
	}
	// Copy constructor
	public SoldToWholesalers(Product other) {
		super(other);
	}


}
