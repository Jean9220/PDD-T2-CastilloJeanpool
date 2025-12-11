package com.testing.pages;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

public class PracticeFormPage extends PageObject {

    private By firstName = By.id("firstName");
    private By lastName = By.id("lastName");
    private By email = By.id("userEmail");
    private By genderMale = By.cssSelector("label[for='gender-radio-1']");
    private By mobile = By.id("userNumber");
    private By hobby = By.cssSelector("label[for='hobbies-checkbox-1']");
    private By address = By.id("currentAddress");
    private By submit = By.id("submit");

    private By modalTitle = By.id("example-modal-sizes-title-lg");
    private By studentName = By.xpath("//td[text()='Student Name']/following-sibling::td");

    public void openForm() {
        openUrl("https://demoqa.com/automation-practice-form");
    }

    public void enterFirstName(String firstname) {
        $(firstName).type(firstname);
    }

    public void enterLastName(String lastname) {
        $(lastName).type(lastname);
    }

    public void enterEmail(String mail) {
        $(email).type(mail);
    }

    public void selectGenderMale() {
        $(genderMale).click();
    }

    public void enterMobile(String number) {
        $(mobile).type(number);
    }

    public void clickHobby() {
        $(hobby).click();
    }

    public void enterAddress(String addr) {
        $(address).type(addr);
    }

    public void clickSubmit() {
        WebElement btn = getDriver().findElement(submit);
        JavascriptExecutor js = (JavascriptExecutor) getDriver();
        js.executeScript("arguments[0].click();", btn);
    }

    public boolean isModalDisplayed() {
        return find(modalTitle).isVisible();
    }

    public String getModalTitle() {
        return find(modalTitle).getText();
    }

    public String getStudentName() {
        return find(studentName).getText();
    }

    public String getBorderColorFirstName() {
        return find(firstName).getCssValue("border-color");
    }
}