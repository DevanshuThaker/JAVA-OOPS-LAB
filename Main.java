package oops;

import java.util.ArrayList;
import java.util.Scanner;

class Course {
	private int courseId;
	private String courseName;
	private String courseAdmin;
	private int quiz;
	private int handson;
	
	
	public Course(int courseId, String courseName, String courseAdmin, int quiz, int handson) {
		super();
		this.courseId = courseId;
		this.courseName = courseName;
		this.courseAdmin = courseAdmin;
		this.quiz = quiz;
		this.handson = handson;
	}
	public int getCourseId() {
		return courseId;
	}
	public void setCourseId(int courseId) {
		this.courseId = courseId;
	}
	public String getCourseName() {
		return courseName;
	}
	public void setCourseName(String courseName) {
		this.courseName = courseName;
	}
	public String getCourseAdmin() {
		return courseAdmin;
	}
	public void setCourseAdmin(String courseAdmin) {
		this.courseAdmin = courseAdmin;
	}
	public int getQuiz() {
		return quiz;
	}
	public void setQuiz(int quiz) {
		this.quiz = quiz;
	}
	public int getHandson() {
		return handson;
	}
	public void setHandson(int handson) {
		this.handson = handson;
	}
}

public class Main {
	
	public static int findAvgOfQuizByAdmin(Course[] arr, String admin) {
		int sum = 0;
		int count = 0;
		
		for(Course c : arr) {
			if(c.getCourseAdmin().equalsIgnoreCase(admin)) {
				sum += c.getQuiz();
				count++;
			}
		}
		if (count == 0) {
			return 0;
		}
		
		return sum / count;
	}
	
	public static Course[] sortCourseByHandsOn (Course[] arr, int value) {
		ArrayList<Course> list = new ArrayList<>();
		
		for( Course c : arr) {
			if (c.getHandson()< value) {
				list.add(c);
			}
		}
		
		if (list.size()==0) {
			return null;
		}
		
		
		//kubernetes, 10
		//cassendra, 15
		//apache spark, 12
//		for(int i = 0; i<list.size() - 1; i++) {
//			
//			
//			//kubernetes
//			//cassendra, 15
//			//apache sparke, 12
//			for(int j = i + 1; j<list.size(); j++) {
//				if(list.get(i).getHandson() > list.get(j).getHandson()) {
//					Course temp = list.get(i);
//					
//					list.set(i, list.get(j));
//					list.set(j, temp);
//				}
//			}
//		}
		
		list.sort((a,b) -> a.getHandson() - b.getHandson());
		return list.toArray(new Course[0]);
	}
	
	
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
		Course [] arr = new Course[4];
		
		for(int i = 0; i<4; i++) {
			int courseId = scanner.nextInt();
			scanner.nextLine();
			String courseName = scanner.nextLine();
			String courseAdmin = scanner.nextLine();
			int quiz = scanner.nextInt();
			int handson = scanner.nextInt();
			
			scanner.nextLine();
			
			
			arr[i] = new Course(courseId, courseName, courseAdmin, quiz, handson);
		}
		
		
		String admin = scanner.nextLine();
		int value = Integer.parseInt(scanner.nextLine());
		
		int avg = findAvgOfQuizByAdmin(arr, admin);
		
		if (avg == 0) 
			System.out.println("No Course Found");
		else System.out.println(avg);
		
		Course result[] = sortCourseByHandsOn(arr, value);
		
		if (result == null) {
			System.out.println("No course found with mentioned attribute.");
		}else {
			for(Course course : result) {
				System.out.println(course.getCourseName());
			}
		}
	}
}
