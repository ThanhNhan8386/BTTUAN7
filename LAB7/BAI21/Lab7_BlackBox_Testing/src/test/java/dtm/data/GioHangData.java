package dtm.data;

import org.testng.annotations.DataProvider;

public class GioHangData {
    
    @DataProvider(name = "productData")
    public Object[][] productData() {
        return new Object[][] {
            {"Sauce Labs Backpack", "$29.99"},
            {"Sauce Labs Bike Light", "$9.99"},
            {"Sauce Labs Bolt T-Shirt", "$15.99"},
            {"Sauce Labs Fleece Jacket", "$49.99"},
            {"Sauce Labs Onesie", "$7.99"},
            {"Test.allTheThings() T-Shirt (Red)", "$15.99"}
        };
    }
    
    @DataProvider(name = "multipleProductData")
    public Object[][] multipleProductData() {
        return new Object[][] {
            {new String[]{"Sauce Labs Backpack", "Sauce Labs Bike Light"}, 2},
            {new String[]{"Sauce Labs Bolt T-Shirt", "Sauce Labs Fleece Jacket", "Sauce Labs Onesie"}, 3}
        };
    }
}