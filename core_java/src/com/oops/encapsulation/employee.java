package com.oops.encapsulation;

public class employee {
	private String name;
	private int age;
	private double sal;

	public void gett(String name) {
		this.name = name;
	}

	public void gett1(int age) {
		this.age = age;
	}

	public void gett2(int sal) {
		this.sal = sal;
	}

	public String getname() {
		return name;
	}

	public int getage() {
		return age;
	}

	public double getsal() {
		return sal;
	}

}
