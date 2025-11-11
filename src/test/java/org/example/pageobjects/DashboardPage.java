package org.example.pageobjects;

import io.appium.java_client.android.AndroidDriver;
import org.example.base.Base;
import org.openqa.selenium.By;

public class DashboardPage  extends Base {
    private final By pageTitle = By.name("General Store");
    private final By spinnerCountry = By.id("com.androidsample.generalstore:id/spinnerCountry");
    private final By userName = By.xpath("//android.widget.EditText[@resource-id=\"com.androidsample.generalstore:id/nameField\"]");
    private final By radioMale = By.id("com.androidsample.generalstore:id/radioMale");
    private final By radioFemale = By.id("com.androidsample.generalstore:id/radioFemale");
    private final By buttonLetsShop = By.id("com.androidsample.generalstore:id/btnLetsShop");

    public DashboardPage(AndroidDriver driver) {
        super(driver);
    }

    public String getPageTitle(By pageTitle) {
        return getText(pageTitle);
    }

    public void selectCountry(By spinnerCountry) {
        click(spinnerCountry);
       // driver.findElement("new UiSelector().text(\"Some Text\")");
    }

    public void enterName(By userName,String text){
        type(userName,"Apoorva");
    }

}
