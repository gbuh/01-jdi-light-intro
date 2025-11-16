package fewpageobjects;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
//import org.junit.jupiter.api.AfterAll;
//import org.junit.jupiter.api.BeforeAll;
import pageobject.uiobjects.example.baeldung.BaeldungSite;

import static com.epam.jdi.light.driver.WebDriverFactory.close;
import static com.epam.jdi.light.elements.init.PageFactory.initElements;
import static com.epam.jdi.light.logger.LogLevels.STEP;
import static com.epam.jdi.light.settings.WebSettings.logger;
import static pageobject.uiobjects.example.baeldung.BaeldungSite.homePage;

public interface TestsInit {
    @BeforeSuite(alwaysRun = true)
//    @BeforeAll
    static void setUp() {
        logger.setLogLevel(STEP);
        initElements(BaeldungSite.class);
        homePage.open();
    }

    @AfterSuite(alwaysRun = true)
//    @AfterAll
    static void teardown() {
        close();
    }
}
