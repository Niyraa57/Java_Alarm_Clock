package alrmclock;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.LocalTime;
import java.util.Scanner;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

public class alarmClock implements Runnable{

	private final LocalTime alarmTime;
	private final String filePath;
	private final Scanner scan;
	
	alarmClock(LocalTime alarmTime, String filePath, Scanner scan){
		this.alarmTime = alarmTime;
		this.filePath = filePath;
		this.scan = scan;
	}
	
	@Override
	public void run() {
		
		while(LocalTime.now().isBefore(alarmTime)) {
			
			try {
				Thread.sleep(1000);
				
				System.out.printf("\r%02d:%02d:%02d",
				                          LocalTime.now().getHour(),
				                          LocalTime.now().getMinute(),
										  LocalTime.now().getSecond());
				
			} catch (InterruptedException e) {
				System.out.println("Thread Interrupted");
			}
		}

		System.out.println("\nAlarm! Alarm! Alarm!");
		playSound();
		
	}
	private void playSound() {
	     File audioFile = new File(filePath);
		 try(AudioInputStream audioStream = AudioSystem.getAudioInputStream(audioFile)) {
			Clip clip = AudioSystem.getClip();
			clip.open(audioStream);
			clip.start();
			System.out.println("Press Enter to stop the alarm");
			scan.nextLine();
			clip.stop();
			scan.close();
			
		}catch(FileNotFoundException e) {
			System.out.println("couldn't locate the file");
		}catch(IOException e) {
			System.out.println("something went wrong");
			System.out.println(e);
		} catch (UnsupportedAudioFileException e) {
			System.out.println("Unsupported audio file");
		} catch (LineUnavailableException e) {
			System.out.println("Unable to access source");
		}
	}

}
