package FinalProject;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

import shippingCompanies.DhlCompany;
import shippingCompanies.FedxCompany;
import shippingCompanies.ShippingCompany;
import shopProducts.Product;
import shopProducts.SoldInStore;
import shopProducts.SoldThroughWebsite;
import shopProducts.SoldToWholesalers;

public class ShopData implements Serializable  {

	private static ShopData ShopData_instance = null;

	private Set<Country> countries;
	private Map<Product, String> products;
	private Set<Customer> customers;
	private List<Order> allOrders;
	private Set<ShippingCompany> shipingCompanies ;

	private UserImputManger inpt;

	private String[] dataNameToFile = { "countries", "products", "customers", "allOrders"};

	private StoreMenue store_menu;

	public void addDefultComponies() {


		DhlCompany dhl = new DhlCompany("Avi", "0526985814");
		FedxCompany fedx = new FedxCompany("bob","0528994444");
		shipingCompanies.add(dhl);
		shipingCompanies.add(fedx);
	}


	public ShopData() {

		this.shipingCompanies =  new HashSet<ShippingCompany>();
		this.allOrders = new ArrayList<Order>();
		this.customers = new HashSet<Customer>();
		this.products = new HashMap<Product,String>();
		this.countries = new HashSet<Country>();
		this.inpt = new UserImputManger();
		this.store_menu = new StoreMenue();
		//this.fileInOutManager = new FileManager();

	}

	public void RunMainMenuu() {
		while(true) {
			store_menu.printMenu();
			store_menu.makeSelection(store_menu.takeInputsMenu());

		}

	}


	public void takeBackup() {
		try { 
			//save products
			if (this.products.size()>0) {
				FileOutputStream products_fos = new FileOutputStream("productsBackup.bin"); 
				ObjectOutputStream products_oos = new ObjectOutputStream(products_fos); 
				products_oos.writeObject(this.products); 
				System.out.println("a total of " + this.products.size() + " products has been saved successfully");
			}

			//save orders
			if (this.allOrders.size() > 0) {
				FileOutputStream orders_fos = new FileOutputStream("ordersBackup.bin"); 
				ObjectOutputStream orders_oos = new ObjectOutputStream(orders_fos); 
				orders_oos.writeObject(this.allOrders); 
				System.out.println("a total of " + this.allOrders.size() + " orders has been saved successfully");
			}

			//save countries
			if (this.countries.size() >0) {
				FileOutputStream country_fos = new FileOutputStream("countriesBackup.bin"); 
				ObjectOutputStream country_oos = new ObjectOutputStream(country_fos); 
				country_oos.writeObject(this.countries); 
				System.out.println("a total of " + this.countries.size() + " countries has been saved successfully");
			}

			//save customers
			if (this.customers.size()>0) {
				FileOutputStream customer_fos = new FileOutputStream("customersBackup.bin"); 
				ObjectOutputStream customer_oos = new ObjectOutputStream(customer_fos); 
				customer_oos.writeObject(this.customers); 
				System.out.println("a total of " + this.customers.size() + " customers has been saved successfully");
			}

			//save shipping_companies
			if (this.shipingCompanies.size()>0) {
				FileOutputStream shipping_companies_fos = new FileOutputStream("shipping_companiesBackup.bin"); 
				ObjectOutputStream shipping_companies_oos = new ObjectOutputStream(shipping_companies_fos); 
				shipping_companies_oos.writeObject(this.shipingCompanies); 
				System.out.println("a total of " + this.shipingCompanies.size() + " shipping companies has been saved successfully");
			}


		} 
		catch (IOException e) { 
			e.printStackTrace(); 
		} 
	}

	public void restoreBackup() {

		try {
			// load products
			FileInputStream products_fis = new FileInputStream("productsBackup.bin");
			ObjectInputStream products_ois = new ObjectInputStream(products_fis);
			this.products = (Map<Product, String>) products_ois.readObject();
			System.out.println("a total of " + this.products.size() + " products has been loaded successfully");
			//load orders
			FileInputStream orders_fis = new FileInputStream("ordersBackup.bin");
			ObjectInputStream orders_ois = new ObjectInputStream(orders_fis);
			this.allOrders = (List<Order>) orders_ois.readObject();
			System.out.println("a total of " + this.allOrders.size() + " orders has been loaded successfully");

			//load countries
			FileInputStream countries_fis = new FileInputStream("countriesBackup.bin");
			ObjectInputStream countries_ois = new ObjectInputStream(countries_fis);
			this.countries = (Set<Country>) countries_ois.readObject();
			System.out.println("a total of " + this.countries.size() + " countries has been loaded successfully");

			//load customers
			FileInputStream customers_fis = new FileInputStream("customersBackup.bin");
			ObjectInputStream customers_ois = new ObjectInputStream(customers_fis);
			this.customers = (Set<Customer>) customers_ois.readObject();
			System.out.println("a total of " + this.customers.size() + " customers has been loaded successfully");

			//load shipping companies
			FileInputStream shipping_companies_fis = new FileInputStream("shipping_companiesBackup.bin");
			ObjectInputStream shipping_companies_ois = new ObjectInputStream(shipping_companies_fis);
			this.shipingCompanies = (Set<ShippingCompany>) shipping_companies_ois.readObject();
			System.out.println("a total of " + this.shipingCompanies.size() + " shipping companies has been loaded successfully");
		}

		catch (IOException c) {
			System.out.println("Class not found");
			c.printStackTrace();
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}




	public Set<Country> getCountries() {
		return countries;
	}

	public void setCountries(Set<Country> countries) {
		this.countries = countries;
	}

	public Map<Product, String> getProducts() {
		return products;
	}

	public void setProducts(Map<Product, String> products) {
		this.products = products;
	}

	public Set<Customer> getCustomers() {
		return customers;
	}

	public void setCustomers(Set<Customer> customers) {
		this.customers = customers;
	}

	public List<Order> getAllOrders() {
		return allOrders;
	}

	public void setAllOrders(List<Order> allOrders) {
		this.allOrders = allOrders;
	}


	public String[] getDataNameToFile() {
		return dataNameToFile;
	}

	public void setDataNameToFile(String[] dataNameToFile) {
		this.dataNameToFile = dataNameToFile;
	}

	// Check if null add and return Country
	public Country checkAddInCountries(String userCountry) {
		if (countries == null) {
			countries = new HashSet<Country>();
			Country temp = new Country(userCountry);
			countries.add(temp);
			return temp;
		} else {
			if (countries.contains(userCountry)) {
				return new Country(userCountry);
			} else {
				Country temp = new Country(userCountry);
				countries.add(temp);
				return temp;
			}
		}
	}

	public Product searchForProductByName(Product orderProduct) {

		Iterator<Entry<Product, String> > new_Iterator= this.products.entrySet().iterator();

		// Iterating every set of entry in the HashMap
		while (new_Iterator.hasNext()) {
			Map.Entry<Product, String> new_Map = (Map.Entry<Product, String>)new_Iterator.next();

			if (new_Map.getKey().getProductname().toLowerCase().equals(orderProduct.getProductname().toLowerCase())) {
				Product productToUpdate = new_Map.getKey();
				return productToUpdate;
			}

		}

		return null;


	}

	public void removeOrderFromallOrders(int orderIndex) {

		if (allOrders.size() == 0) {
			System.out.println("The orders are not exist");
		}else {
			for (int i = allOrders.size()-1 ; i >= orderIndex  ; i--) {
				Order deletedOrder = this.allOrders.get(i);
				deletedOrder.printDeleteOrderToCustomer();
				deletedOrder.getOrderProduct().setStock( deletedOrder.getOrderProduct().getStock() + deletedOrder.getQuantity() );
				this.allOrders.remove(i); //delete order

			}
		}
	}


	// Check if null add and return products
	public Product checkAddInProducts(String userproduct, String makat) {

		if (products == null) {
			products = new HashMap<Product, String>();
			Product temp = new Product(userproduct);
			temp.setProductInfo();
			products.put(temp, makat);
			return temp;
		} else {
			if (products.containsKey(userproduct) && products.containsValue(makat)) {
				Product temp = new Product(products.getOrDefault(userproduct, makat));
				return temp;
			} else {
				Product temp = new Product(userproduct);
				temp.setProductInfo();
				products.put(temp, makat);
				return temp;
			}
		}
	}

	public Set<ShippingCompany> getShipingCompanies() {
		return shipingCompanies;
	}


	public void setShipingCompanies(Set<ShippingCompany> shipingCompanies) {
		this.shipingCompanies = shipingCompanies;
	}


	// Check if null add and return Customer
	public Customer checkAddInCustomer(String userCustomer, String number) {
		if (customers == null) {
			customers = new HashSet<Customer>();
			Customer temp = new Customer(userCustomer, number);
			customers.add(temp);
			return temp;
		} else {
			if (customers.contains(userCustomer)) {
				Customer temp = new Customer(userCustomer, number);

				return temp;
			} else {
				Customer temp = new Customer(userCustomer, number);
				customers.add(temp);
				return temp;
			}
		}
	}



	// Get Singelton instace of shop data base
	public static  ShopData getInstance() {

		if (ShopData_instance == null) {
			ShopData_instance = new ShopData();
		}

		return ShopData_instance;
	}



	public void setByFileName(String name,Object obj,ShopData data) {

		switch (name) {
		case "countries": {
			setCountries((Set<Country>)obj);
		}
		case "products": {
			setProducts((Map<Product,String>)obj);
		}
		case "customers": {
			setCustomers((Set<Customer>)obj);
		}
		case "allOrders": {
			setAllOrders((List<Order>)obj);
		}
		default:
		}
	}
	public Collection<?>  getByFileName(String name) {

		switch (name) {
		case "countries": {
			return this.getCountries();
		}
		case "products": {
			return (Collection<?>) this.getProducts();
		}
		case "customers": {
			return this.getCustomers();
		}
		case "allOrders": {
			return this.getAllOrders();
		}
		default: return null;
		}

	}

	public List<Product> FilterProducts (int productType) {


		Iterator<Entry<Product, String> > new_Iterator= products.entrySet().iterator();
		List<Product> foundedProducts = new ArrayList<Product>();

		// Iterating every set of entry in the HashMap
		while (new_Iterator.hasNext()) {
			Map.Entry<Product, String> new_Map = (Map.Entry<Product, String>)new_Iterator.next();

			//sold through website
			if (productType == 0) {
				if (new_Map.getKey() instanceof SoldThroughWebsite ) {
					Product oneProduct = new_Map.getKey();
					foundedProducts.add(oneProduct);
				}
			}

			//sold through store
			else if (productType == 1) {
				if (new_Map.getKey() instanceof SoldInStore ) {
					Product oneProduct = new_Map.getKey();
					foundedProducts.add(oneProduct);
				}
			}
			else if (productType == 2) {
				if (new_Map.getKey() instanceof SoldToWholesalers ) {
					Product oneProduct = new_Map.getKey();
					foundedProducts.add(oneProduct);
				}
			}


		}
		return foundedProducts;


	}




}
