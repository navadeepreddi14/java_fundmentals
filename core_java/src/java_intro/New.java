package java_intro;

public class New {
	static void nava(int n) {
		int count=0;
		while(n!=0) {
			n/=10;
			count++;
		}
		System.out.println(count);
	}

	public static void main(String[] args) {
			nava(230);

	}

}
