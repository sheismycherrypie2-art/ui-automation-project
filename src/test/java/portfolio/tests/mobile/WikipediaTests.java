package portfolio.tests.mobile;

import io.appium.java_client.android.AndroidDriver;
import org.testng.ITestResult;
import org.testng.annotations.*;
import portfolio.drivers.AndroidDriverFactory;
import portfolio.pages.mobile.ArticleScreen;
import portfolio.pages.mobile.HomeScreen;
import portfolio.pages.mobile.SearchScreen;
import portfolio.utils.FailureArtifacts;

import static org.testng.Assert.*;

public class WikipediaTests {
    private AndroidDriver driver;
    private HomeScreen home;

    @BeforeMethod
    public void setUp() throws Exception {
        driver = AndroidDriverFactory.create();
        home = new HomeScreen(driver).waitUntilReady();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        if (driver != null) {
            try { FailureArtifacts.capture(driver, result); }
            finally {
                try { driver.quit(); }
                finally { driver = null; }
            }
        }
    }

    @Test(description = "MOB-01: home screen and search editor")
    public void openSearchFromHome() {
        assertTrue(home.isReady(), "Wikipedia home/search screen isn't displayed");
        SearchScreen search = home.openSearch();
        assertTrue(search.isSearchInputVisible(), "Search input isn't displayed");
    }

    @DataProvider(name = "articleTitles")
    public Object[][] articleTitles() {
        return new Object[][] { {"Berlin"}, {"Linux"} };
    }

    @Test(dataProvider = "articleTitles", description = "MOB-02: search returns matching article")
    public void findMatchingArticle(String article) {
        SearchScreen search = home.openSearch();
        search.searchFor(article);
        assertEquals(search.query(), article);
        assertEquals(search.resultTitle(article), article);
    }

    @Test(description = "MOB-03: replace query and verify new matching result")
    public void replaceSearchQuery() {
        SearchScreen search = home.openSearch();
        search.searchFor("Berlin");
        assertEquals(search.resultTitle("Berlin"), "Berlin");
        search.searchFor("Tokyo");
        assertEquals(search.query(), "Tokyo");
        assertEquals(search.resultTitle("Tokyo"), "Tokyo");
    }

    @Test(description = "MOB-04: open article and verify its title")
    public void openArticleAndCheckTitle() {
        SearchScreen search = home.openSearch();
        search.searchFor("Linux");
        assertEquals(search.resultTitle("Linux"), "Linux");
        ArticleScreen article = search.openArticle("Linux");
        assertTrue(article.articleVisible(), "Article WebView and controls aren't visible");
        assertEquals(article.heading("Linux"), "Linux");
    }
}
