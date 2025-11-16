package listeners;

import io.qameta.allure.AllureLifecycle;
import io.qameta.allure.model.TestResultContainer;

public class CustomAllureLifecycle extends AllureLifecycle {

    public CustomAllureLifecycle() {
    }

    @Override
    public void startTestContainer(TestResultContainer container) {
        // Custom logic before starting a test container
    }

    @Override
    public void writeTestCase(String uuid) {
        // Custom logic before writing a test result
        // If you want to prevent Allure from writing the test result, simply do nothing in this method
    }
}
