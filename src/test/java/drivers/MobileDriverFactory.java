package drivers;

import config.ConfigReader;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.SessionNotCreatedException;

import java.net.URI;
import java.net.URL;

public class MobileDriverFactory {

    private MobileDriverFactory() {
    }

    public static AndroidDriver createAndroidDriver() {
        UiAutomator2Options options = new UiAutomator2Options()
                .setPlatformName(ConfigReader.get("mobile.platformName"))
                .setDeviceName(ConfigReader.get("mobile.deviceName"))
                .setAutomationName(ConfigReader.get("mobile.automationName"))
                .setAppPackage(ConfigReader.get("mobile.appPackage"))
                .setAppActivity(ConfigReader.get("mobile.appActivity"));

        String appiumUrl = ConfigReader.get("mobile.appiumUrl");
        try {
            URL url;
            try {
                url = URI.create(appiumUrl).toURL();
            } catch (java.net.MalformedURLException urlException) {
                throw new RuntimeException("Invalid Appium URL: " + appiumUrl, urlException);
            }
            return new AndroidDriver(url, options);
        } catch (Exception e) {
            if (is404(e) && appiumUrl != null && !appiumUrl.contains("/wd/hub")) {
                String urlWithHub = appendWdHub(appiumUrl);
                try {
                    System.out.println("[INFO] Initial Appium connection failed (404). Retrying with: " + urlWithHub);
                    URL fallbackUrl;
                    try {
                        fallbackUrl = URI.create(urlWithHub).toURL();
                    } catch (java.net.MalformedURLException urlException) {
                        throw new RuntimeException("Invalid fallback Appium URL: " + urlWithHub, urlException);
                    }
                    return new AndroidDriver(fallbackUrl, options);
                } catch (Exception fallbackException) {
                    throw new RuntimeException(
                            "Не удалось создать сессию Appium. Похоже, сервер отвечает 404.\n"
                                    + "Проверьте base-path:\n"
                                    + "- Если Appium запущен без base-path (часто Appium 2): mobile.appiumUrl=http://127.0.0.1:4723\n"
                                    + "- Если Appium запущен с --base-path /wd/hub (часто Appium 1 или кастомный запуск): mobile.appiumUrl=http://127.0.0.1:4723/wd/hub\n"
                                    + "Текущее значение: " + appiumUrl + "\n"
                                    + "Оригинальная ошибка: " + e.getMessage() + "\n"
                                    + "Ошибка fallback: " + fallbackException.getMessage(),
                            e
                    );
                }
            }
            if (e instanceof SessionNotCreatedException) {
                throw e;
            }
            throw new RuntimeException("Failed to create Appium driver session: " + e.getMessage(), e);
        }
    }

    private static boolean is404(Exception e) {
        String message = e.getMessage();
        return message != null && message.contains("Response code 404");
    }

    private static String appendWdHub(String baseUrl) {
        if (baseUrl.endsWith("/")) {
            return baseUrl + "wd/hub";
        }
        return baseUrl + "/wd/hub";
    }
}



