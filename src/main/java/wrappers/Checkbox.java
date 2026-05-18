package wrappers;

import lombok.extern.log4j.Log4j2;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

@Log4j2
public class Checkbox {

    WebDriver driver;
    String label;

    public Checkbox(WebDriver driver, String label) {
        this.driver = driver;
        this.label = label;
    }

    public void clickCheckbox() {
        log.info("Click checkbox '{}'", label);
        driver.findElement(By.xpath(String.format("//input[@type='checkbox' and contains(@name, '%s')]", label))).click();
    }
}
