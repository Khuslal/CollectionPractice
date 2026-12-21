package com.collections.hashMap;

import java.util.HashMap;
import java.util.Map;

public class EmployeeSalary {
	public void addEmployeeSalary() {
		HashMap<String, Integer> map = new HashMap<>();
		map.put("Khuslal", 45000);
		map.put("Rajiv", 50000);
		map.put("Dhanraj", 145000);
		map.put("Shubham", 14000);

		int highestSal = Integer.MIN_VALUE;
		String employeeWithHighestSal = "";
		
		int lowestSal = Integer.MAX_VALUE;
		String employeeWithLowestSal = "";
		
		for (Map.Entry<String, Integer> s : map.entrySet()) {
			System.out.println(s.getKey() + ":" + s.getValue());
			if (highestSal < s.getValue()) {
				highestSal = s.getValue();
				employeeWithHighestSal = s.getKey();
			}
			
			if (lowestSal > s.getValue()) {
				lowestSal = s.getValue();
				employeeWithLowestSal = s.getKey();
			}
		}
		System.out.println("Employee with lowest salary :" + lowestSal + " is :" + employeeWithLowestSal);
		System.out.println("Employee with highest salary :" + highestSal + " is :" + employeeWithHighestSal);
	}
}
