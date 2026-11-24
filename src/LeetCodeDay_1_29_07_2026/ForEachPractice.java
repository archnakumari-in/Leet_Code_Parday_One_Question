package LeetCodeDay_1_29_07_2026;

import java.util.ArrayList;
import java.util.List;

public class ForEachPractice {

	public static void main(String[] args) {

		List<String> employees = new ArrayList<>();

		employees.add("Rahul");
		employees.add("Priya");
		employees.add("Amit");
		employees.add("Neha");
		employees.add("Rohit");

		for (String employee : employees) {
			System.out.println(employee);
		}
	}
}