package utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateTimeUtility {
	
	public static String getDate() {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		String currentDate = LocalDateTime.now().format(formatter);
		
		
		
		return currentDate;
	}

}
