package com.horizonOrbit.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	private WebDriver driver;
	
	@FindBy(xpath="//*[@id='nav-link-accountList']/a") private WebElement signInBtn;
	@FindBy(id="ap_email_login") private WebElement ap_email_login;
	@FindBy(xpath="//*[@id='continue']/span/input") private WebElement loginContinue;
    
	
	@FindBy(id="username") private WebElement username;
    @FindBy(id="password") private WebElement password;
    @FindBy(id="login") private WebElement loginBtn;

    
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    
    public void gotoLoginPage() {
    	signInBtn.click();
    }
    
    public void AmazonLogin() {
    	
    }
    
    
    public void login(String user, String pass) {
        username.sendKeys(user);
        password.sendKeys(pass);
        loginBtn.click();
    }

}
