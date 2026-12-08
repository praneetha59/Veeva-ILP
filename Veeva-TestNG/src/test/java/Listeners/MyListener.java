package Listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;
public class MyListener implements ITestListener {
    public void onTestStart(ITestResult result) {
        System.out.println("Started: " + result.getName());
    }
    public void onTestSuccess(ITestResult result) {
        System.out.println("Passed: " + result.getName());
    }
    public void onTestFailure(ITestResult result) {
        System.out.println("Failed: " + result.getName());
    }
}