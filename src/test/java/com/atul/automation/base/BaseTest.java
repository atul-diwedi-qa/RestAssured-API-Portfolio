package com.atul.automation.base;

import com.atul.automation.config.ConfigManager;
import io.restassured.RestAssured;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.ThreadContext;
import org.testng.annotations.BeforeClass;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.text.SimpleDateFormat;
import java.util.Date;

public class BaseTest {
    protected Logger log;

    @BeforeClass
    public void setUp() throws FileNotFoundException {
        RestAssured.baseURI = ConfigManager.BASE_URL;
        RestAssured.useRelaxedHTTPSValidation();

        new File("logs").mkdirs();
        String className = this.getClass().getSimpleName();
        String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
        String logFileName = className + "_" + timestamp;
        String logFilePath = "logs/" + logFileName + ".log";

        ThreadContext.put("logFileName", logFileName);
        log = LogManager.getLogger(this.getClass());

        PrintStream logStream = new PrintStream(new FileOutputStream(logFilePath, true));
        RestAssured.replaceFiltersWith(
                new RequestLoggingFilter(logStream),
                new ResponseLoggingFilter(logStream)
        );
    }
}
