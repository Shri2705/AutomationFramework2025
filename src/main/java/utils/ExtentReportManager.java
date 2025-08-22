package utils;

import java.util.Date;

public class ExtentReportManager {
private static ExtentReportManager extent;
private static ExtentTest test;
public static ExtentReport getReportInstance() {
	if(extent== null) {
	String timestamp=new SimpleDataFormat("yyyy-MM-dd-HH-mm-ss").format(new Date());
	String reportPath="reports/ExtentReport" + timestamp + ".html";
}
	return extent;
}
