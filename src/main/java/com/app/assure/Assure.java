/*
 * package com.app.assure;
 * 
 * import static io.restassured.RestAssured.*;
 * 
 * import org.testng.Assert; import org.testng.annotations.AfterClass; import
 * org.testng.annotations.Test;
 * 
 * import com.aventstack.extentreports.ExtentReports; import
 * com.aventstack.extentreports.ExtentTest; import
 * com.aventstack.extentreports.reporter.ExtentSparkReporter; import
 * com.aventstack.extentreports.markuputils.MarkupHelper;
 * 
 * import io.restassured.response.Response;
 * 
 * public class Assure {
 * 
 * ExtentReports extent; ExtentTest test;
 * 
 * @Test public void getProductById() {
 * 
 * // 1️⃣ Initialize Extent Report ExtentSparkReporter reporter = new
 * ExtentSparkReporter("reports/GetProductReport.html"); extent = new
 * ExtentReports(); extent.attachReporter(reporter);
 * 
 * test = extent.createTest("GET Product API Test");
 * 
 * // 2️⃣ Send GET request Response response = given() .queryParam("id", 2)
 * .when() .get("https://dummyjson.com/products");
 * 
 * // 3️⃣ Log request info test.info("GET request sent to DummyJSON API");
 * 
 * // 4️⃣ Log response code int statusCode = response.getStatusCode();
 * test.info("Response Code: " + statusCode);
 * 
 * // 5️⃣ Log response body (IMPORTANT FIX) test.info("Response Body:");
 * test.info(MarkupHelper.createCodeBlock( response.getBody().asString() ));
 * 
 * // 6️⃣ Assertion Assert.assertEquals(statusCode, 200,
 * "Status code validation failed");
 * test.pass("Status code validated successfully"); }
 * 
 * @AfterClass public void tearDown() { extent.flush(); } }
 */