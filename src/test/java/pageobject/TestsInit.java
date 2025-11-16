package pageobject;

import io.qameta.allure.Allure;
import listeners.CustomAllureLifecycle;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
//import org.junit.jupiter.api.AfterAll;
//import org.junit.jupiter.api.BeforeAll;
import pageobject.uiobjects.example.site.SiteJdi;

import static com.epam.jdi.light.driver.WebDriverFactory.close;
import static com.epam.jdi.light.elements.init.PageFactory.initElements;
import static com.epam.jdi.light.logger.LogLevels.STEP;
import static com.epam.jdi.light.settings.WebSettings.logger;

public interface TestsInit {
//public class TestsInit {
    @BeforeSuite(alwaysRun = true)
//    @BeforeAll
    public static void setUp() {
        Allure.setLifecycle(new CustomAllureLifecycle());
        logger.setLogLevel(STEP);
        initElements(SiteJdi.class);
    }

    @AfterSuite(alwaysRun = true)
//    @AfterAll
    public static void teardown() {
        close();
    }
}
