package pages.login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pages.base.BasePage;
import pages.profile.ProfilePage;
import pages.registration.RegistrationPage;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    private final By title = By.xpath("//h1");
    private final By emailField = By.xpath("//input[@name='email']");
    private final By passwordField = By.xpath("//input[@name='password']");
    private final By signInButton = By.xpath("//button[@type='submit']");
    private final By registrationLink = By.xpath("//a[@data-login-link='LoginPageLink']/span");
    private final By signOutIcon = By.xpath("//img[@alt='Sign Out']");


    public LoginPage fillEmail(String email) {
        type(emailField, email);
        return this;
    }

    public LoginPage fillPassword(String password) {
        type(passwordField, password);
        return this;
    }

    public ProfilePage submitLogin() {
        click(signInButton);
        waitElementIsVisible(signOutIcon);
        return new ProfilePage(driver);
    }

    public RegistrationPage selectRegistration() {
        click(registrationLink);
        return new RegistrationPage(driver);
    }

    public ProfilePage loginUser(String email, String password) {
        return fillEmail(email).fillPassword(password).submitLogin();
    }


}
