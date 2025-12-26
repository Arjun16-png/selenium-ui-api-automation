package utils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtil {
    
    public static String take (WebDriver driver, String testName){
        try {
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            
            Path dir = Path.of("target", "screenshots");
            Files.createDirectories(dir);

            String safe = testName. replaceAll("[^a-zA-Z0-9-_\\.]", "_");
            Path dest = dir.resolve(safe + " .png");

            Files.copy(src.toPath(), dest);
            return dest.toString();
        } catch (IOException e){
            return "FAILED_TO_SCREENSHOT: " + e.getMessage();
        }
    }
}
