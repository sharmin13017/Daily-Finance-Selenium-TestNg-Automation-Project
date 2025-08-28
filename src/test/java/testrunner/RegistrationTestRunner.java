package testrunner;

import com.github.javafaker.Faker;
import config.Setup;
import config.UserModel;
import org.json.simple.JSONObject;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.RegistrationPage;
import utils.Utils;

import javax.naming.ConfigurationException;

import java.io.IOException;
import java.time.Duration;

public class RegistrationTestRunner extends Setup {

    @Test(priority = 5, description = "User can not register by using already registered")
    public void userRegByUsedEmail() throws InterruptedException, IOException, org.json.simple.parser.ParseException, ConfigurationException, org.apache.commons.configuration.ConfigurationException {
        RegistrationPage userReg=new RegistrationPage(driver);
        Faker faker=new Faker();
        userReg.btnRegister.click();
        String firstname=faker.name().firstName();
        String lastname=faker.name().lastName();
        String email = Utils.getLatestUserProperty("email");
        String password="1240";
        String phonenumber= "01505"+Utils.generateRandomNumber(100000,999999);
        String address=faker.address().fullAddress();
        UserModel userModel=new UserModel();
        userModel.setFirstname(firstname);
        userModel.setLastname(lastname);
        userModel.setEmail(email);
        userModel.setPassword(password);
        userModel.setPhonenumber(phonenumber);
        userModel.setAddress(address);
        userReg.doRegistration(userModel);

        //assertion
        //Thread.sleep(2000);
        doRegAssertion("already exists");


    }
    @Test(priority = 4, description = "User can register by providing all info")
    public void userRegByAllFields() throws InterruptedException,IOException, org.json.simple.parser.ParseException,ConfigurationException, org.apache.commons.configuration.ConfigurationException{
        RegistrationPage userReg=new RegistrationPage(driver);
        Faker faker=new Faker();
        userReg.btnRegister.click();
        String firstname=faker.name().firstName();
        String lastname=faker.name().lastName();
        String email = "sharminakhter1120"+Utils.generateRandomNumber(1000,9999)+"@gmail.com";
        String password="1234";
        String phonenumber= "01305"+Utils.generateRandomNumber(100000,999999);
        String address=faker.address().fullAddress();
        UserModel userModel=new UserModel();
        userModel.setFirstname(firstname);
        userModel.setLastname(lastname);
        userModel.setEmail(email);
        userModel.setPassword(password);
        userModel.setPhonenumber(phonenumber);
        userModel.setAddress(address);
        userReg.doRegistration(userModel);

        //assertion
        //Thread.sleep(2000);
        doRegAssertion("successfully");

        JSONObject userObj=new JSONObject();
        userObj.put("firstName",firstname);
        userObj.put("lastName",lastname);
        userObj.put("email",email);
        userObj.put("password",password);
        userObj.put("phoneNumber",phonenumber);
        userObj.put("address",address);
        Utils.saveUserInfo("./src/test/resources/users.json",userObj);
        // Waiting for register test Link to be loaded and clickable properly
        Thread.sleep(2000);
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.elementToBeClickable(userReg.btnRegister));
    }

    @Test(priority = 3, description = "User can register by providing only mandatory info",enabled = true)
    public void userRegByMandatoryFields() throws IOException, org.json.simple.parser.ParseException, InterruptedException, ConfigurationException, org.apache.commons.configuration.ConfigurationException {
        RegistrationPage userReg=new RegistrationPage(driver);
        Faker faker=new Faker();

        userReg.btnRegister.click();
        String firstname=faker.name().firstName();
        String email = "sharminakhter1120"+Utils.generateRandomNumber(1000,9999)+"@gmail.com";
        String password="1234";
        String phonenumber= "01505"+Utils.generateRandomNumber(100000,999999);
        UserModel userModel=new UserModel();
        userModel.setFirstname(firstname);
        userModel.setEmail(email);
        userModel.setPassword(password);
        userModel.setPhonenumber(phonenumber);
        userReg.doRegistration(userModel);
        Thread.sleep(6000);
        doRegAssertion("successfully");



        JSONObject userObj=new JSONObject();
        userObj.put("firstName",firstname);
        userObj.put("email",email);
        userObj.put("password",password);
        userObj.put("phoneNumber",phonenumber);

        Utils.saveUserInfo("./src/test/resources/users.json",userObj);
        // Waiting for register text Link to be loaded and clickable properly
       //Thread.sleep(2000);
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.elementToBeClickable(userReg.btnRegister));
    }

    @Test(priority = 1, description = "User can not register by missing any one mandatory info")
    public void userRegMissingAnyMandatoryField() throws IOException, org.json.simple.parser.ParseException, InterruptedException {
        RegistrationPage userReg=new RegistrationPage(driver);
        Faker faker=new Faker();
        userReg.btnRegister.click();
        String firstname=faker.name().firstName();
        String email = "sharminakhter1120"+Utils.generateRandomNumber(1000,999);
        String password="";
        String phonenumber= "01709"+Utils.generateRandomNumber(100000,999999);
        UserModel userModel=new UserModel();
        userModel.setFirstname(firstname);
        userModel.setEmail(email);
        userModel.setPassword(password);
        userModel.setPhonenumber(phonenumber);
        userReg.doRegistration(userModel);

        invalidRegAssertion( "password" , "Please fill out this field" );

        // Going Back To the registration Page
        driver.findElement(By.tagName("a")).click();

        // Waiting for register button to be loaded and clickable properly
        // Thread.sleep(3000);
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(40));
        wait.until(ExpectedConditions.elementToBeClickable(userReg.btnRegister));


    }


    @Test(priority = 2, description = "User can not register by Invalid EMail" )
    public void userRegWithInvalidEmail() throws IOException, ParseException, InterruptedException {
        RegistrationPage userReg=new RegistrationPage(driver);
        Faker faker=new Faker();
        userReg.btnRegister.click();
        String firstname=faker.name().firstName();
        String email = "abcdefg";
        String password="1230";
        String phonenumber= "01505"+Utils.generateRandomNumber(100000,999999);
        UserModel userModel=new UserModel();
        userModel.setFirstname(firstname);
        userModel.setEmail(email);
        userModel.setPassword(password);
        userModel.setPhonenumber(phonenumber);
        userReg.doRegistration(userModel);

        invalidRegAssertion("email","Please include an '@' in the email address");

        // Going Back To the registration Page
        driver.findElement(By.tagName("a")).click();

        // Waiting for register button to be loaded and clickable properly
        // Thread.sleep(3000);
        WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(40));
        wait.until(ExpectedConditions.elementToBeClickable(userReg.btnRegister));


    }



    public void invalidRegAssertion(String id, String msg) throws InterruptedException {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(id)));
        String errorMessageActual = element.getAttribute("validationMessage");
        String errorMessageExpected = msg;
        System.out.println(errorMessageActual);

        SoftAssert softAssert = new SoftAssert(); //soft assertion
        softAssert.assertTrue(errorMessageActual.contains(errorMessageExpected));
        //softAssert.assertTrue(errorMessageExpected.contains(errorMessageActual));
        softAssert.assertAll();
    }

    public void doRegAssertion(String expectedMsg) throws InterruptedException {
        Thread.sleep(1000);

        String successMessageActual= driver.findElement(By.className("Toastify__toast")).getText();
        String successMessageExpected=expectedMsg;
        System.out.println(successMessageActual);
        Assert.assertTrue(successMessageActual.contains(successMessageExpected));
    }

    public void assertRegistrationEmail(String fname) throws ConfigurationException, org.apache.commons.configuration.ConfigurationException, IOException {

        String confirmationEmailActual = Utils.readLatestMail();
        String confirmationEmailExpected = "Dear "+ fname  + ", Welcome to our platform!";
        System.out.println(confirmationEmailActual);
        Assert.assertTrue( confirmationEmailActual.contains(confirmationEmailExpected) );

    }
}
