package Arrays;

public class sum_arr {

	public static void main(String[] args) {
		int count = 0;

		int[] arr = { 10, 100, 10, -20, 9, 100, 67, 100, -4, -4, 90 };
		for (int i = 0; i < arr.length; i++) {
			for (int j = i + 1; j < arr.length; j++) {

				count++;
				System.out.println(i + " " + j);

			}
		}
		System.out.println(count);
	}

}