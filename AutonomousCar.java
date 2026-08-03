package oops;

import java.util.Scanner;

class Car {
	int carId;
	String brand;
	int noOfTestsConducted;
	int noOfTestPassed;
	String environment;
	String grade;
	
	public Car(int carId, String brand, int noOfTestsConducted, int noOfTestPassed,String environment) {
		super();
		this.carId = carId;
		this.brand = brand;
		this.noOfTestsConducted = noOfTestsConducted;
		this.noOfTestPassed = noOfTestPassed;
		this.environment = environment;
	}
	public int getCarId() {
		return carId;
	}
	public void setCarId(int carId) {
		this.carId = carId;
	}
	public String getBrand() {
		return brand;
	}
	public void setBrand(String brand) {
		this.brand = brand;
	}
	public int getNoOfTestsConducted() {
		return noOfTestsConducted;
	}
	public void setNoOfTestsConducted(int noOfTestsConducted) {
		this.noOfTestsConducted = noOfTestsConducted;
	}
	public int getNoOfTestPassed() {
		return noOfTestPassed;
	}
	public void setNoOfTestPassed(int noOfTestPassed) {
		this.noOfTestPassed = noOfTestPassed;
	}
	public String getEnvironment() {
		return environment;
	}
	public void setEnvironment(String environment) {
		this.environment = environment;
	}
	public String getGrade() {
		return grade;
	}
	public void setGrade(String grade) {
		this.grade = grade;
	}
	
}


public class AutonomousCar {
	
	public static int findTestPassedByEnv (Car[] arr, String environment) {
		int sum = 0;
		for(Car car : arr) {
			if (car.getEnvironment().equalsIgnoreCase(environment)) {
				sum+=car.getNoOfTestPassed();
			}
		}
		return sum;
	}
	
	public static Car updateCarGrade (Car[] arr, String brand) {
		for(Car car : arr) {
			if (car.getBrand().equalsIgnoreCase(brand)) {
				int result = car.getNoOfTestPassed()*100/car.getNoOfTestsConducted();
				if (result >= 80) {
					car.setGrade("A1");
				}else {
					car.setGrade("B2");
				}
			}
			return car;
		}
		return null;
	}
	public static void main(String[] args) {

	    Scanner scanner = new Scanner(System.in);

	    Car[] arr = new Car[4];

	    for (int i = 0; i < 4; i++) {

	        int carId = Integer.parseInt(scanner.nextLine());
	        String brand = scanner.nextLine();
	        int noOfTestsConducted = Integer.parseInt(scanner.nextLine());
	        int noOfTestsPassed = Integer.parseInt(scanner.nextLine());
	        String environment = scanner.nextLine();

	        arr[i] = new Car(
	                carId,
	                brand,
	                noOfTestsConducted,
	                noOfTestsPassed,
	                environment
	        );
	    }

	    String environment = scanner.nextLine();
	    String brand = scanner.nextLine();

	    int totalTestsPassed = findTestPassedByEnv(arr, environment);

	    if (totalTestsPassed > 0) {
	        System.out.println(totalTestsPassed);
	    } else {
	        System.out.println("There are no tests passed in this particular environment");
	    }

	    Car car = updateCarGrade(arr, brand);

	    if (car != null) {
	        System.out.println(car.getBrand() + "::" + car.getGrade());
	    } else {
	        System.out.println("No Car is available with the specified brand");
	    }

	    scanner.close();
	}
}
