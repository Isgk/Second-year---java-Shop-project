package FinalProject;

import shopProducts.Product;

public class OrderMemento {
	private final Customer customer;
	private final Product product;
    private final Invoice orderInvoice ;
    private final int quantity;
    
    public OrderMemento(Customer customer, Product product, Invoice invoice, int quantity) {
        this.customer = new Customer(customer);
        this.product = new Product(product);
		this.orderInvoice= new Invoice(invoice);
		this.quantity = quantity;
    }

    public Customer getCustomer() {
        return this.customer;
    }

    public Product getProduct() {
        return this.product;
    }
    
    public Invoice getInvoice() {
    	return this.orderInvoice;
    }

	public int getQuantity() {
		return quantity;
	}
    
    
   
}
    
