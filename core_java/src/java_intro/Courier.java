package java_intro;

public class Courier {
	static {
		System.out.println("Welcome to Quickship Courier");
	}
	String courier_name;
	int courierid;
	String source;
	String destination;
	double weight;
	double deliveryamount;

	static int totalcouriers;
	static double total_weight;
	static double toal_amount_collected;
	static int price_per_kg = 100;

	void bookCourier() {
		totalcouriers += 1;
		total_weight += weight;
		deliveryamount = weight * price_per_kg;
		toal_amount_collected += deliveryamount;
		System.out.println("your booking is successful");
		System.out.println("________________________________");

	}

	void courierDetails() {
		System.out.println("courier name---->     " + courier_name);
		System.out.println("courier id---->      " + courierid);
		System.out.println("from---->          " + source);
		System.out.println("destination---->      " + destination);
		System.out.println("weight---->           " + weight);
		System.out.println("delivery amount---->  " + deliveryamount);
		System.out.println("_______________________________________");

	}

	static void today_collection() {
		System.out.println("today total couriers ----> " + totalcouriers);
		System.out.println("total weight---->         " + total_weight);
		System.out.println("total amount collected----> " + toal_amount_collected);
	}

	public static void main(String[] args) {
		Courier sc = new Courier();
		sc.courier_name = "DTDC";
		sc.courierid = 123012121;
		sc.deliveryamount = 0;
		sc.source = "vizag";
		sc.destination = "hyd";
		sc.weight = 20;
		sc.bookCourier();
		sc.courierDetails();
		Courier.today_collection();

		Courier sc1 = new Courier();
		sc1.courier_name = "shadowfax";
		sc1.courierid = 123121213;
		sc1.source = "kakianda";
		sc1.destination = "bobbili";
		sc1.weight = 13;
		sc1.bookCourier();
		sc1.courierDetails();
		Courier.today_collection();
	}

}
