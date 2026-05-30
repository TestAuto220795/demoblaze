package utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoggerUtility {
	
	public static Logger getLogger(Class<?> clazz) {
		Logger logger = LogManager.getLogger(clazz);
		return logger;
	}

}
