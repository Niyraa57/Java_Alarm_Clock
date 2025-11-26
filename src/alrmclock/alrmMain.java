package alrmclock;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class alrmMain {
	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
		LocalTime alarmTime = null;
		String filePath = "src\\good for the ghost - Alge.wav";

		while(alarmTime == null) {
		try {
			System.out.print("Enter the alarmtime(HH:MM:SS):");
			String inputTime = scan.nextLine();
			alarmTime = LocalTime.parse(inputTime, formatter);
			System.out.println("Alarm set for " + alarmTime);
		}catch(DateTimeParseException e) {
			System.out.println("Invalid format please use HH:MM:SS");
		}
		}
		
		alarmClock alarm = new alarmClock(alarmTime, filePath, scan);
		Thread alarmThread = new Thread(alarm);
		alarmThread.start();
		
	}

}
