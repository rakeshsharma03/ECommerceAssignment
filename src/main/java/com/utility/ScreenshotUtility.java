package com.utility;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtility {

    public static String captureScreenshot(WebDriver driver,
                                           String testName)
                                           throws IOException {

        TakesScreenshot ts = (TakesScreenshot) driver;

        File source = ts.getScreenshotAs(OutputType.FILE);

        String time = new SimpleDateFormat("yyyyMMdd_HHmmss")
                .format(new Date());

        String path = "./Screenshots/"
                + testName
                + "_"
                + time
                + ".png";

        File destination = new File(path);

        FileUtils.copyFile(source, destination);

        return path;

    }

}