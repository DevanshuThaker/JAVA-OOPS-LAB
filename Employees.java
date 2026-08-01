package oops;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Employee{
	int employeeId;
	String name;
	String branch;
	double rating;
	boolean company_transport;
	
	
	public Employee(int employeeId, String name, String branch, double rating, boolean company_transport) {
		super();
		this.employeeId = employeeId;
		this.name = name;
		this.branch = branch;
		this.rating = rating;
		this.company_transport = company_transport;
	}
	public int getEmployeeId() {
		return employeeId;
	}
	public void setEmployeeId(int employeeId) {
		this.employeeId = employeeId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getBranch() {
		return branch;
	}
	public void setBranch(String branch) {
		this.branch = branch;
	}
	public double getRating() {
		return rating;
	}
	public void setRating(double rating) {
		this.rating = rating;
	}
	public boolean isCompany_transport() {
		return company_transport;
	}
	public void setCompany_transport(boolean company_transport) {
		this.company_transport = company_transport;
	}
	
	
}
public class Employees {
	
	public static int findCountOfEmployeesUsingCompTransport(Employee[] arr, String department) {
		int count = 0;
		
		for(Employee employee : arr) {
			if (employee.getBranch().equals(department)
			        && employee.isCompany_transport()) {

			    count++;
			}
		}
		if (count == 0) {
			return 0;
		}
		
		return count;
	}
	
	public static Employee findEmployeeWithSecondHighestRating (Employee[] arr) {
		List<Employee> list = new ArrayList<>();
		
		for(Employee employee : arr) {
			if (employee.isCompany_transport() == false) {
			    list.add(employee);
			}
		}
		
		if (list.size() < 2) {
			return null;
		}
		list.sort((e1, e2)-> Double.compare(e2.getRating(), e1.getRating()));
		
		return list.get(1);
	}
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner scanner = new Scanner(System.in);
		
		Employee[] arr = new Employee[4];
		
		for(int i = 0; i<4; i++) {
			int employeeId = Integer.parseInt(scanner.nextLine());
			String name = scanner.nextLine();
			String branch = scanner.nextLine();
			double rating = Double.parseDouble(scanner.nextLine());
			boolean company_transport = Boolean.parseBoolean(scanner.nextLine());
			
			
			arr[i] = new Employee(employeeId, name, branch, rating, company_transport);
			
		}
		String branch = scanner.nextLine();
		int count = findCountOfEmployeesUsingCompTransport(arr, branch);
		
		
		if(count>0)
		    System.out.println(count);
		else
		    System.out.println("No such Employees");
		
		Employee employee = findEmployeeWithSecondHighestRating(arr);
		
		if(employee == null) {
		    System.out.println("All Employees using company transport");
		}
		else {
		    System.out.println(employee.getEmployeeId());
		    System.out.println(employee.getName());
		}
	}

}
