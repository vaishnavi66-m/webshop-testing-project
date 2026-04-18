package utils;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.imageio.ImageIO;

import org.openqa.selenium.WebDriver;

import ru.yandex.qatools.ashot.AShot;
import ru.yandex.qatools.ashot.Screenshot;
import ru.yandex.qatools.ashot.shooting.ShootingStrategies;

public class ScreenShots {

    public void takeScreenshot(WebDriver driver, String name) {

        try {

            // Generate timestamp
            String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

            // Create screenshots directory if it doesn't exist
            File folder = new File("screenshots");
            if (!folder.exists()) {
                folder.mkdirs();
            }

            // Take full page screenshot
            Screenshot screenshot = new AShot()
                    .shootingStrategy(ShootingStrategies.viewportPasting(1000))
                    .takeScreenshot(driver);

            // Save screenshot
            File dest = new File(folder + "/" + name + "_" + timeStamp + ".png");

            ImageIO.write(screenshot.getImage(), "PNG", dest);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}