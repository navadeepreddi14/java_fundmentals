package java_intro;

import java.util.Scanner;

public class arrays {

	public static int sum_ar(int[] arr) {
		int sum = 0;
		for (int i = 0; i < arr.length; i++) {
			sum += arr[i];
		}
		return sum;

	}

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println(sc);
		System.out.print("enter the size of the array:");
		int size = sc.nextInt();
		int[] arr = new int[size];
		System.out.print("enter the array elements :");
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		int total_arr = sum_ar(arr);
		System.out.println("sum of the array is :" + total_arr);

	}

}
