package shopProducts;
import java.io.Serializable;
import java.util.*;

public class SoldInStore extends Product  implements Serializable {


	//constructor
	public SoldInStore(String productname, int costPrice, int sellingPrice, int stock,int weight) {
		super(productname, costPrice, sellingPrice, stock,weight);

	}
	// Copy constructor
	public SoldInStore(Product other) {
		super(other);
	}

}
