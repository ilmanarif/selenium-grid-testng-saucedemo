package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductPage {

    WebDriver driver;


    @FindBy(id = "shopping_cart_container")
     WebElement cart;
    @FindBy(id = "checkout")
    WebElement chkout;


    public void selectItems(String... itemNames) {
        for (String itemName : itemNames) {
            By item = By.xpath("//div[contains(text(),'" + itemName + "')]//ancestor::div[@class='inventory_item_description']//button[contains(@data-test, 'add-to-cart')]");
            driver.findElement(item).click();

        }
    }

    public void selectChart() {
        cart.click();

    }

    public void selectCheckout() {
       chkout.click();
    }

    public ProductPage(WebDriver driver) {
        if (driver == null) {
            throw new IllegalArgumentException("Driver cannot be null");
        }
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }


}
