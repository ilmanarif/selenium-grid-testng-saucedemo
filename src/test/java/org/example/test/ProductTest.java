package org.example.test;

import org.example.pages.ProductPage;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;

public class ProductTest extends BestTest{

    ProductPage product;

    @Test
    public void productForm() {
        product = new ProductPage(driver);
        product.selectItems("Sauce Labs Bolt T-Shirt", "Sauce Labs Backpack");
        product.selectChart();
        product.selectCheckout();
    }




}
