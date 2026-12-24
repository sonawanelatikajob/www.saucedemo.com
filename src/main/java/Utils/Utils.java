package Utils;

import Base.BasePage;

import java.io.InputStream;
import java.util.Properties;

public class Utils {
    Properties properties = new Properties();
    public Utils()
    {

        String filePath = "test.properties";
        try (InputStream inputStream = BasePage.class.getClassLoader().getResourceAsStream(filePath)) {
            properties.load(inputStream);
        } catch (Exception ex) {
        }
    }
    public String getvalue(String key)
    {
       return properties.getProperty(key);
    }

}
