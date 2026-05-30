package config;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Config {
	
	public static final int EXPLICIT_WAIT = 15;

    public static final String BASE_URL =
            "https://www.demoblaze.com/";

    public static final String REPORTS_FOLDER =
            "target/reports/";

    public static final String SCREENSHOTS_FOLDER =
            "target/screenshots/";
    
    public static final String timeStamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));

    public static final String LOGS_FOLDER =
            "target/logs/";

    public static final String BROWSER =
            System.getProperty("browser", "chrome");
    
    
    
    public static final String username = "demoblaze";
    public static final String password = "demo1blaze";

    public static void initFolders() {

        new File(REPORTS_FOLDER).mkdirs();
        new File(SCREENSHOTS_FOLDER).mkdirs();
        new File(LOGS_FOLDER).mkdirs();
    }
}