package testBase;

import java.util.HashMap;
import java.util.Map;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.asserts.SoftAssert;

import coreUtilities.testbase.TestBase;

public class AppTestBase extends TestBase {

    public static final Logger logger = LogManager.getLogger();

    public String projectBaseDirPath = System.getProperty("user.dir");
    public String config_filePath = projectBaseDirPath + "/src/main/resources/config.xlsx";
    public String testDataFilePath = projectBaseDirPath + "/src/test/java/testdata/";
    public String db_filepath = projectBaseDirPath + "/src/main/resources/db_config.xlsx";

    public SoftAssert softAssert;

    @BeforeMethod
    public void setUp() throws Exception {

        softAssert = new SoftAssert();

        Map<String, String> map = new HashMap<>();

        map.put("browser", "Chrome");
        map.put("url", "https://demo.automationtesting.in/Register.html");
        map.put("pageloadtimeout", "30");
        map.put("implicitwaittime", "10");

        initialize(map);
    }

    @AfterMethod
    public void tearDown() {
        browserTearDown();
    }
}