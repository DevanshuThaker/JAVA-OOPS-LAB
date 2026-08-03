package oops;
	
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

class Player {
	int playerId;
	String skill;
	String level;
	int points;
	
	
	public Player(int playerId, String skill, String level, int points) {
		super();
		this.playerId = playerId;
		this.skill = skill;
		this.level = level;
		this.points = points;
	}
	public int getPlayerId() {
		return playerId;
	}
	public void setPlayerId(int playerId) {
		this.playerId = playerId;
	}
	public String getSkill() {
		return skill;
	}
	public void setSkill(String skill) {
		this.skill = skill;
	}
	public String getLevel() {
		return level;
	}
	public void setLevel(String level) {
		this.level = level;
	}
	public int getPoints() {
		return points;
	}
	public void setPoints(int points) {
		this.points = points;
	}
}
public class Solution {
	
	
	public static int findPointsForGivenSkill (Player[] arr, String skill) {
		int sum = 0;
		
		for(Player player : arr) {
			if (player.getSkill().equalsIgnoreCase(skill)) {
				sum+=player.getPoints();
			}
		}
		
		if (sum == 0) {
			return 0;
		}
		
		return sum;
	}
	
	public static Player getPlayerBasedOnLevel(Player[] arr, String skill, String level) {
		
		List<Player> list = new ArrayList<>();
		
		for(Player player : arr) {
			if (player.getSkill().equalsIgnoreCase(skill) && player.getLevel().equalsIgnoreCase(level) && player.getPoints() >= 20) {
				list.add(player);
			}
		}
		
		if (list.size() == 0) {
			return null;
		}
		return list.get(0);
	}
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		Player[] arr = new Player[4];
		
		for(int i = 0; i<4; i++) {
			int playerId = Integer.parseInt(scanner.nextLine());
			String skil = scanner.nextLine();
			String level = scanner.nextLine();
			int points = Integer.parseInt(scanner.nextLine());
			
			arr[i] = new Player(playerId, skil, level, points);
		}
		
		String skill = scanner.nextLine();
		String level= scanner.nextLine();
		
		int result = findPointsForGivenSkill(arr, skill);
		
		if (result == 0) 
			System.out.println("The given Skill is not available");
		else 
			System.out.println(result);
		
		
		Player player = getPlayerBasedOnLevel(arr, skill, level);
		
		if(player == null) 
			System.out.println("No player is available with specified level, skill \r\n"
					+ "and eligibility points");
		else 
			System.out.println(player.getPlayerId());
	}
}
