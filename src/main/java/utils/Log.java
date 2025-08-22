package utils;

import java.util.logging.LogManager;

import org.testng.log4testng.Logger;

public class Log {
private static final Logger logger=LogManager.getLogger(Log.class);
public static void info(String message) {
	logger.info(message);
}
public static void warm(String message) {
	logger.warn(message);
}
}
