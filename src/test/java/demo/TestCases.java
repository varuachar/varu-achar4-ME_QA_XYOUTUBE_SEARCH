
package demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.asserts.SoftAssert;
import demo.wrappers.Wrappers;

import org.openqa.selenium.JavascriptExecutor;

import java.time.Duration;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.net.URLEncoder;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public class TestCases {

    WebDriver driver;
    Wrappers wrappers;

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wrappers = new Wrappers(driver);
    }

    @Test
    public void testCase01() {

        wrappers.navigateTo("https://www.youtube.com/about/");

        String currentUrl = wrappers.getCurrentUrl();

        System.out.println("Current URL: " + currentUrl);

        Assert.assertTrue(currentUrl.contains("about.youtube"));

        System.out.println("TestCase01 Passed");
    }






@Test
public void testCase02() throws InterruptedException {

    SoftAssert softAssert = new SoftAssert();

    // Step 1: Open YouTube Movies
    driver.get("https://www.youtube.com/feed/storefront");

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

    wait.until(ExpectedConditions.presenceOfElementLocated(
        By.tagName("body")
    ));

    // Step 2: Find Top Selling
    WebElement topSelling = wait.until(
        ExpectedConditions.presenceOfElementLocated(
            By.xpath("//*[normalize-space()='Top selling']")
        )
    );

    // Step 3: Scroll to Top Selling
    ((JavascriptExecutor) driver).executeScript(
        "arguments[0].scrollIntoView(true);", topSelling
    );

    Thread.sleep(2000);


// Step 4: Scroll Top Selling carousel to the extreme right

WebElement shelf = topSelling.findElement(
    By.xpath("./ancestor::ytd-shelf-renderer[1]")
);

for (int i = 0; i < 30; i++) {

    List<WebElement> nextButtons = shelf.findElements(
        By.xpath(".//button[@aria-label='Next']")
    );

    if (nextButtons.isEmpty()) {
        break;
    }

    WebElement nextButton = nextButtons.get(0);

    if ("true".equals(nextButton.getAttribute("aria-disabled"))) {
        break;
    }

    ((JavascriptExecutor) driver).executeScript(
        "arguments[0].click();", nextButton
    );

    Thread.sleep(800);
}


WebElement section = topSelling.findElement(
    By.xpath("./ancestor::*[.//*[contains(text(),'Buy or rent')]][1]")
);
// Step 5: Get all movie cards in Top Selling
List<WebElement> movieCards = section.findElements(
    By.cssSelector("ytd-grid-movie-renderer")
);

// Get the last movie at the extreme right
WebElement lastMovie = movieCards.get(movieCards.size() - 1);

String lastMovieText = lastMovie.getText();

System.out.println("Extreme Right Movie:");
System.out.println(lastMovieText);


// Step 6: Soft Assert - Check Mature rating A

boolean isMature = Pattern.compile(
    "(?m)^\\s*A\\s*$"
).matcher(lastMovieText).find();

boolean ratingFound = Pattern.compile(
    "(?m)^\\s*(A|U/A|U)\\s*$"
).matcher(lastMovieText).find();

System.out.println("Is movie marked A for Mature? " + isMature);

softAssert.assertTrue(
    ratingFound,
    "Movie maturity rating is missing"
);


// Step 7: Soft Assert - Check movie category
boolean categoryExists =
    lastMovieText.contains("Comedy") ||
    lastMovieText.contains("Animation") ||
    lastMovieText.contains("Drama") ||
    lastMovieText.contains("Action and adventure") ||
    lastMovieText.contains("Horror") ||
    lastMovieText.contains("Romance") ||
    lastMovieText.contains("Indian cinema");

softAssert.assertTrue(
    categoryExists,
    "Movie category not found"
);

// Step 8: Complete Soft Assertions
softAssert.assertAll();
}



@Test
public void testCase03() throws InterruptedException {

    SoftAssert softAssert = new SoftAssert();

    driver.get("https://www.youtube.com/music");
    Thread.sleep(5000);

    // Locate the first music section
    WebElement firstSection = driver.findElement(
        By.xpath("//ytd-rich-shelf-renderer[.//span[@id='title' and contains(.,\"Today's biggest hits\")]]")
    );

    ((JavascriptExecutor) driver).executeScript(
        "arguments[0].scrollIntoView(true);", firstSection
    );

    Thread.sleep(2000);

    // Scroll horizontally to the extreme right

// Scroll horizontally to the extreme right
for (int i = 0; i < 20; i++) {

    List<WebElement> nextButtons = firstSection.findElements(
        By.id("next-button")
    );

    if (nextButtons.isEmpty()) {
        System.out.println("Next button not found");
        break;
    }

    WebElement nextButton = nextButtons.get(0);

    Boolean clicked = (Boolean) ((JavascriptExecutor) driver).executeScript(
        "var host = arguments[0];" +
        "var button = host.shadowRoot ? host.shadowRoot.querySelector('button') : host.querySelector('button');" +
        "if (button && button.getAttribute('aria-disabled') !== 'true' && !button.disabled) {" +
        "button.click(); return true;" +
        "}" +
        "return false;",
        nextButton
    );

    if (!clicked) {
        System.out.println("Reached the end of the playlist carousel");
        break;
    }

    Thread.sleep(1000);
}

    // Get playlists from the first section
    List<WebElement> playlists = firstSection.findElements(
        By.cssSelector("ytd-rich-item-renderer")
    );

    System.out.println("TOTAL PLAYLISTS: " + playlists.size());

for (int i = 0; i < playlists.size(); i++) {

    WebElement playlist = playlists.get(i);

    String name = playlist.findElement(
        By.cssSelector("h3.ytLockupMetadataViewModelHeadingReset")
    ).getText();

    String count = playlist.findElement(
        By.cssSelector(".ytBadgeShapeText")
    ).getText();

    System.out.println(
        "Playlist " + (i + 1) + ": " + name + " - " + count
    );
}

// Inspect the carousel's next button
String buttonInfo = (String) ((JavascriptExecutor) driver).executeScript(
    "var el = arguments[0].querySelector('#next-button');" +
    "return el ? el.outerHTML : 'Next button element not found';",
    firstSection
);

System.out.println("NEXT BUTTON HTML: " + buttonInfo);
}






@Test
public void testCase04() throws InterruptedException {

    SoftAssert softAssert = new SoftAssert();

    driver.get("https://www.youtube.com/news");

    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

    // Wait for Latest news posts heading
    WebElement heading = wait.until(
        ExpectedConditions.presenceOfElementLocated(
            By.xpath("//*[contains(normalize-space(.),'Latest news posts')]")
        )
    );

    ((JavascriptExecutor) driver).executeScript(
        "arguments[0].scrollIntoView(true);", heading
    );

    Thread.sleep(3000);

    // Locate the first three posts after the heading
    List<WebElement> posts = driver.findElements(
        By.xpath(
            "//*[contains(normalize-space(.),'Latest news posts')]" +
            "/following::ytd-rich-item-renderer"
        )
    );

    System.out.println("TOTAL POSTS FOUND: " + posts.size());

    int totalLikes = 0;

    softAssert.assertTrue(
        posts.size() >= 3,
        "Less than 3 news posts found"
    );

    for (int i = 0; i < Math.min(3, posts.size()); i++) {

        WebElement post = posts.get(i);

        String postText = post.getText();

        System.out.println("\nNEWS POST " + (i + 1));
        System.out.println("POST DETAILS: " + postText);

        // Extract numeric likes
        java.util.regex.Matcher matcher =
            java.util.regex.Pattern.compile(
                "(?m)^([0-9]+(?:\\.[0-9]+)?[KMB]?)$"
            ).matcher(postText);

        int likes = 0;

        if (matcher.find()) {
            String likesValue = matcher.group(1);

            if (likesValue.endsWith("K")) {
                likes = (int)(Double.parseDouble(
                    likesValue.replace("K", "")) * 1000);
            } else if (likesValue.endsWith("M")) {
                likes = (int)(Double.parseDouble(
                    likesValue.replace("M", "")) * 1000000);
            } else {
                likes = (int) Double.parseDouble(likesValue);
            }
        }

        totalLikes += likes;

        System.out.println("LIKES: " + likes);
    }

    System.out.println("\nTOTAL LIKES: " + totalLikes);

    softAssert.assertAll();
}


@Test(dataProvider = "youtubeSearchData",
      dataProviderClass = demo.utils.ExcelDataProvider.class)
public void testCase05(String searchItem) throws Exception {

    long targetViews = 100000000L;
    long totalViews = 0;

    Set<String> processedVideos = new HashSet<>();

    System.out.println("\nSEARCH ITEM: " + searchItem);

    // Step 1: Search YouTube
    String url = "https://www.youtube.com/results?search_query="
        + URLEncoder.encode(searchItem, "UTF-8");

    driver.get(url);

    WebDriverWait wait = new WebDriverWait(
        driver, Duration.ofSeconds(20)
    );

    wait.until(ExpectedConditions.presenceOfElementLocated(
        By.cssSelector("ytd-video-renderer")
    ));

    // Step 2: Collect views and scroll
    
// Step 2: Collect views and scroll

int previousVideoCount = 0;
int noNewResults = 0;

for (int scroll = 0; scroll < 250; scroll++) {

    List<WebElement> videos = driver.findElements(
        By.cssSelector("ytd-video-renderer")
    );

    for (WebElement video : videos) {
        try {
            WebElement titleElement = video.findElement(
                By.cssSelector("a#video-title")
            );

            String title = titleElement.getAttribute("title");
            String videoId = titleElement.getAttribute("href");

            if (videoId == null || videoId.isEmpty()) {
                videoId = title;
            }

            if (videoId == null || !processedVideos.add(videoId)) {
                continue;
            }

            List<WebElement> metadata = video.findElements(
                By.cssSelector("#metadata-line span, .inline-metadata-item")
            );

            long views = -1;

            for (WebElement item : metadata) {
                views = convertCountToNumber(item.getText().trim());

                if (views >= 0) {
                    break;
                }
            }

            if (views >= 0) {
                totalViews += views;

                System.out.println("Video: " + title);
                System.out.println("Views: " + views);
                System.out.println("Running Total: " + totalViews);
            }

            if (totalViews >= targetViews) {
                break;
            }

        } catch (Exception e) {
            // Skip unavailable video details
        }
    }

    if (totalViews >= targetViews) {
        break;
    }

    ((JavascriptExecutor) driver).executeScript(
        "window.scrollTo(0, document.documentElement.scrollHeight);"
    );

    Thread.sleep(3000);

    int currentVideoCount = driver.findElements(
        By.cssSelector("ytd-video-renderer")
    ).size();

    if (currentVideoCount <= previousVideoCount) {
        noNewResults++;
    } else {
        noNewResults = 0;
    }

    previousVideoCount = currentVideoCount;

    if (noNewResults >= 12) {
        System.out.println("No more new videos loaded.");
        break;
    }
}



    System.out.println("\nSEARCH ITEM: " + searchItem);
    System.out.println("UNIQUE VIDEOS: " + processedVideos.size());
    System.out.println("TOTAL VIEWS: " + totalViews);
    System.out.println("TARGET VIEWS: " + targetViews);

    Assert.assertTrue(
        totalViews >= targetViews,
        "Could not reach 10 crore views for: " + searchItem
    );
}


// Convert K, M, B view counts into numbers
// Convert K, M, B, Lakh and Crore view counts into numbers

public long convertCountToNumber(String text) {

    Matcher matcher = Pattern.compile(
        "(?i)(\\d+(?:,\\d{3})*(?:\\.\\d+)?)\\s*" +
        "(K|M|B|L|Lakh|Lakhs|Cr|Crore|Crores)?\\s*(views?)?"
    ).matcher(text);

    if (!matcher.find()) {
        return -1;
    }

    String suffix = matcher.group(2);
    String viewsWord = matcher.group(3);

    if (suffix == null && viewsWord == null) {
        return -1;
    }

    double number = Double.parseDouble(
        matcher.group(1).replace(",", "")
    );

    if (suffix != null) {
        switch (suffix.toUpperCase()) {
            case "K":
                number *= 1000;
                break;
            case "M":
                number *= 1000000;
                break;
            case "B":
                number *= 1000000000;
                break;
            case "L":
            case "LAKH":
            case "LAKHS":
                number *= 100000;
                break;
            case "CR":
            case "CRORE":
            case "CRORES":
                number *= 10000000;
                break;
            default:
                break;
        }
    }

    return (long) number;
}







    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}







