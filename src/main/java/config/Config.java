package config;

import java.io.InputStream;
import java.util.Properties;

public class Config {
    
    public static final Properties props = new Properties();

    static {
        try (InputStream is = 
            Config.class.getClassLoader().getResourceAsStream("config.properties")
        ) {
            if (is == null){
                throw new RuntimeException("config.properties not found in classpath");
            }
            props.load(is);
        }
        catch(Exception e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
    }

    public static String uiBaseUrl(){
        return props.getProperty("ui.baseUrl");
    }

    public static String apiBaseUrl(){
        return props.getProperty("api.baseUrl");
    } 

    public static String browser(){
        return props.getProperty("browser", "chrome");
    }

    public static int timeoutSeconds(){
        return Integer.parseInt(props.getProperty("timeout.seconds", "10"));
    }
}