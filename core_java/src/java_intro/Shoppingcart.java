package java_intro;

public class Shoppingcart {

	int items;
	double totalAmount;
	String orderplaced = "No";

	static String website = "Pizzahut";

	void addItem() {
		items++;
		System.out.println("Item added successfully");
	}

	void placeOrder() {
		orderplaced = "Yes";
		System.out.println("Order placed successfully");
	}

	void displayCart() {
		System.out.println("Website      : " + website);
		System.out.println("Items        : " + items);
		System.out.println("Total Amount : " + totalAmount);
		System.out.println("Order Placed : " + orderplaced);
		System.out.println("----------------------------");
	}

	static void changeWebsite() {
		website = "Dominos";
	}

	static void displayWebsite() {
		System.out.println("Website : " + website);
	}

	public static void main(String[] args) {

		Shoppingcart sc1 = new Shoppingcart();
		Shoppingcart sc2 = new Shoppingcart();

		sc1.items = 10;
		sc1.totalAmount = 1500.0;

		sc2.items = 20;
		sc2.totalAmount = 2500.0;

		sc1.displayCart();
		sc2.displayCart();

		sc1.placeOrder();
		sc2.addItem();

		changeWebsite();
		displayWebsite();

		sc1.displayCart();
		sc2.displayCart();
	}
}