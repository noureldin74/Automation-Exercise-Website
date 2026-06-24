package com.automationexercices.listeners;

import com.automationexercices.FileUtils;
import com.automationexercices.utils.dataReader.PropertyReader;
import com.automationexercices.utils.logs.LogsManager;
import com.automationexercices.validations.Validation;
import org.testng.*;

import java.io.File;

public class TestNGListeners implements ISuiteListener, IExecutionListener,
        IInvokedMethodListener, ITestListener {

    @Override
    public void onStart(ISuite suite) {
        suite.getXmlSuite().setName("Automation Exercise");
    }

    @Override
    public void onExecutionStart() {
        LogsManager.info("Test Execution started");

        cleanTestOutputDirectories();
        LogsManager.info("Directories cleaned");

        createTestOutputDirectories();
        LogsManager.info("Directories created");

        PropertyReader.loadProperties();
        LogsManager.info("Properties loaded");
    }

    @Override
    public void onExecutionFinish() {
        LogsManager.info("Test Execution Finished");
    }

    @Override
    public void beforeInvocation(IInvokedMethod method, ITestResult testResult) {

        if (method.isTestMethod()) {
            LogsManager.info("Test Case " + testResult.getName() + " started");
        }
    }

    @Override
    public void afterInvocation(IInvokedMethod method, ITestResult testResult) {

        if (method.isTestMethod()) {

            switch (testResult.getStatus()) {

                case ITestResult.SUCCESS -> LogsManager.info("Test Case " + testResult.getName() + " PASSED");

                case ITestResult.FAILURE -> LogsManager.error("Test Case " + testResult.getName() + " FAILED");

                case ITestResult.SKIP -> LogsManager.warn("Test Case " + testResult.getName() + " SKIPPED");
            }

            Validation.assertAll(testResult);
        }
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        LogsManager.info("Test Case " + result.getName() + " passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        LogsManager.error("Test Case " + result.getName() + " failed");
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        LogsManager.warn("Test Case " + result.getName() + " skipped");
    }

    // cleaning and creating directories
    private void cleanTestOutputDirectories() {

        FileUtils.cleanDirectory(new File("src/test/resources/downloads/"));
        FileUtils.forceDelete(new File(LogsManager.LOGS_PATH + "logs.log"));
    }

    private void createTestOutputDirectories() {
        FileUtils.createDirectory(
                "src/test/resources/downloads/"
        );
    }
}