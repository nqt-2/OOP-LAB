package hust.soict.it2.garbage;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class GarbageCreator {
	public static void main(String[] args) {
		String filename = "test.exe"; // Change to the path of a large text/binary file on your machine
		byte[] inputBytes = { 0 };
		long startTime, endTime;

		try {
			inputBytes = Files.readAllBytes(Paths.get(filename));
			startTime = System.currentTimeMillis();
			String outputString = "";
			for (byte b : inputBytes) {
				outputString += (char) b;
			}
			endTime = System.currentTimeMillis();
			System.out.println("GarbageCreator (+) time: " + (endTime - startTime) + " ms");
		} catch (IOException e) {
			System.out.println("File not found: " + filename);
		}
	}
}
