package LeetCodeDay_paractis.with.foreachloop;

import java.util.List;

public class ForEachLoop {
	public static void main(String[] args) {

		        EmployeeData data = new EmployeeData();

		        List<String> employees = data.getEmployeeDetals();

		        for (String employee : employees) {

		            System.out.println(employee);
		        }
		    
	}

}
