package eu.tsystems.mms.tic.testframework.mobile.driver;

import eu.tsystems.mms.tic.testframework.appium.AppiumCapabilityHelper;
import eu.tsystems.mms.tic.testframework.utils.CertUtils;
import eu.tsystems.mms.tic.testframework.webdrivermanager.AbstractWebDriverRequest;
import eu.tsystems.mms.tic.testframework.webdrivermanager.AppiumDriverRequest;
import eu.tsystems.mms.tic.testframework.webdrivermanager.WebDriverRequest;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.MutableCapabilities;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Consumer;

public class WebDriverAppiumCapabilties implements Consumer<WebDriverRequest>, AppiumCapabilityHelper {

    /**
     * Testerra sets 'acceptInsecureCerts' in case of using CertUtils or property 'tt.cert.trusted.hosts'
     * For mobile browsers it is added with 'appium' prefix.
     */
    @Override
    public void accept(WebDriverRequest webDriverRequest) {
        if (webDriverRequest instanceof AppiumDriverRequest) {
            CertUtils certUtils = CertUtils.getInstance();
            if (certUtils.isTrustAllHosts() || certUtils.getTrustedHosts().length > 0) {
                Capabilities capabilities = webDriverRequest.getCapabilities();
                capabilities = capabilities.merge(new MutableCapabilities(Map.of(getAppiumCap("acceptInsecureCerts"), true)));
                ((AbstractWebDriverRequest) webDriverRequest).setCapabilities(capabilities);
            }
        }
    }
}
