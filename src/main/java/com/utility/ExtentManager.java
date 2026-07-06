package com.utility;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

    private static ExtentReports extent;
    private static ConfigReader config = new ConfigReader();

    public static ExtentReports getReport() {

        if (extent == null) {

            ExtentSparkReporter spark =
                    new ExtentSparkReporter(config.getReportPath());

            spark.config().setDocumentTitle("Hybrid Framework");
            spark.config().setReportName("Automation Report");

            extent = new ExtentReports();

            extent.attachReporter(spark);

            extent.setSystemInfo("Tester", "Devansh Bajpai");
            extent.setSystemInfo("Framework", "Selenium Hybrid Framework");
            extent.setSystemInfo("Browser", config.getBrowser());
            extent.setSystemInfo("Operating System", System.getProperty("os.name"));
            extent.setSystemInfo("Java Version", System.getProperty("java.version"));

        }

        return extent;
    }
}