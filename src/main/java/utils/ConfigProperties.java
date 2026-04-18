package utils;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigProperties {

    private Properties props;
    private String path;

    public ConfigProperties() {

        path = System.getProperty("user.dir") + "/src/test/resources/testdata/config.properties";
        props = new Properties();

        try (FileInputStream fin = new FileInputStream(path)) {
            props.load(fin);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public String getBrowser() {
        return props.getProperty("browser");
    }

    public String getUrl() {
        return props.getProperty("appurl");
    }

    public String getUser() {
        return props.getProperty("email");
    }

    public String getPswd() {
        return props.getProperty("password");
    }

    // Update password and save to file
    public void setPswd(String pswd) {

        props.setProperty("password", pswd);

        try (FileOutputStream fout = new FileOutputStream(path)) {
            props.store(fout, "Password Updated");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}