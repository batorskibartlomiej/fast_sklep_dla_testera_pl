package pl.akademiaqa.tests;

import com.fasterxml.jackson.databind.annotation.JsonAppend;
import com.microsoft.playwright.*;
import org.junit.jupiter.api.*;
import pl.akademia.qa.utils.Properties;

import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import static pl.akademia.qa.utils.Properties.getProperty;
import static pl.akademia.qa.utils.StringUtils.removeRoundBrackets;

 class BaseTest {

    private static Playwright pw;
    protected static Browser browser;
    protected BrowserContext browserContext;
    protected Page page;

    @BeforeAll
    static void  LaunchBrowser(){
        pw = Playwright.create();
        browser = pw.chromium().launch(new BrowserType.LaunchOptions()
                .setHeadless(Boolean.parseBoolean(getProperty("browser.headless")))
                .setSlowMo(Integer.valueOf(getProperty("browser.slow.mo")))
                .setChannel("chrome"));

    }


    @BeforeEach
    void createContextAndPage(){
        browserContext = browser.newContext();
        if(isTracingEnabled()){
            browserContext.tracing().start(new Tracing.StartOptions()
                .setScreenshots(true)
                .setSnapshots(true)
                .setSources(true));

        page = browserContext.newPage();
        page.setViewportSize(1920,1080);//otwarcie w pelnym oknie
    }}

    @AfterEach
    void closeContext(TestInfo testInfo){
        if(isTracingEnabled()){
        String traceName = "traces/trace_"
                + removeRoundBrackets(testInfo.getDisplayName())
                + "_"+ LocalDateTime.now().format(DateTimeFormatter
                .ofPattern(getProperty("tracing.date.format")))+ ".zip";
        browserContext.tracing().stop(new Tracing.StopOptions().setPath(Paths.get(traceName)));
        browserContext.close();
    }}

    @AfterAll
    static void closeBrowser(){
        pw.close();
    }

    private boolean isTracingEnabled(){
        return  Boolean.parseBoolean(getProperty("tracing.enabled"));

    }
}
