import com.microsoft.playwright.*;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class downloadApp {

    public static void main(String[] args) throws IOException {

        Properties config = new Properties();
        String configData = System.getProperty("user.dir").replace("mobileTesting", "") + "/config.properties";
        config.load(new FileInputStream(configData));

        String platform = config.getProperty("platform");
        String userDir = System.getProperty("user.dir");
        String androidFileName = config.getProperty("androidFileName");
        String iOSFileName = config.getProperty("iosFileName");
        String downloadAppPortal = config.getProperty("downloadAppPortal");

        String link = downloadAppPortal + "/platforms?country=si&environment=uat&release=" + config.getProperty("releaseVersion");
        Playwright playwright = Playwright.create();
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true));
        BrowserContext newContext = browser.newContext(new Browser.NewContextOptions().setAcceptDownloads(true));
        Page page = newContext.newPage();
        page.navigate(link);
        assertThat(page).hasURL(link);

        String firstFilePath = userDir + File.separator + "SI-Mobile-First-2_automation" + File.separator;
        String secondFilePath = userDir + File.separator;

        System.out.println("ovo je link " + link);

        ///////////////////// ANDROID  ////////////////////////
        switch(platform) {

            case "Android":
                // Get the download URL
                System.out.println("Downloading APK.");
                String Href1 = page.locator("body > div.row > div:nth-child(2) > div > a").getAttribute("href");
                String regex = "javascript:downloadFile\\(\"(.*?)\"\\);";

                Pattern pattern = Pattern.compile(regex);
                Matcher matcher = pattern.matcher(Href1);

                String url = null;
                if (matcher.find()) {
                    url = matcher.group(1);
                    System.out.println(url);
                } else {
                    System.out.println("URL was not found.");
                }

                assert url != null;
                URL website = new URL(url);

                // Open the connection and get the input stream
                HttpURLConnection connection = (HttpURLConnection) website.openConnection();
                connection.setRequestMethod("GET"); // Use GET request instead of HEAD
                int responseCode = connection.getResponseCode();

                if (responseCode == HttpURLConnection.HTTP_OK) {

                    try {
                        File firstFile = new File(firstFilePath);
                        File secondFile = new File(secondFilePath);

                        String outputFileString = null;
                        if (firstFile.exists()) {
                            outputFileString = firstFilePath + File.separator + androidFileName;
                        } else if (secondFile.exists()) {
                            outputFileString = secondFilePath + File.separator + androidFileName;
                        }

                        if (outputFileString != null) {
                            // Create an output stream to save the file
                            try (InputStream inputStream = connection.getInputStream();
                                 FileOutputStream fos = new FileOutputStream(outputFileString)) {

                                byte[] buffer = new byte[1024];
                                int bytesRead;
                                while ((bytesRead = inputStream.read(buffer)) != -1) {
                                    fos.write(buffer, 0, bytesRead);
                                }
                                System.out.println("File downloaded successfully to: " + outputFileString);
                            }
                        } else {
                            System.out.println("Not defined path for storing file.");
                        }
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    break;
                } else {
                    System.err.println("HTTP request failed with response code: " + responseCode);
                }
                break;
            /////////////////// IOS ////////////////////////
            case "IOS":
                // Get the download URL
                System.out.println("Downloading IPA.");
                String input = page.locator("body > div.row > div:nth-child(1) > div > a").getAttribute("href");
                String decodedUrl = URLDecoder.decode(input, StandardCharsets.UTF_8);
                decodedUrl = decodedUrl.replace(".plist", ".ipa");
                System.out.println("Extracted URL: " + decodedUrl);

                int startIndex = decodedUrl.indexOf("https://");
                int endIndex = decodedUrl.lastIndexOf(".ipa") + 4;

                String extractedUrl = decodedUrl.substring(startIndex, endIndex);
                System.out.println("Extracted URL and replaced plist with ipa: " + extractedUrl);

                // Open the connection and get the input stream
                URL websiteIOS = new URL(extractedUrl);
                HttpURLConnection connectionIOS = (HttpURLConnection) websiteIOS.openConnection();
                connectionIOS.setRequestMethod("GET"); // Use GET request instead of HEAD
                int responseCodeIOS = connectionIOS.getResponseCode();

                if (responseCodeIOS == HttpURLConnection.HTTP_OK) {

                    try {
                        File firstFile = new File(firstFilePath);
                        File secondFile = new File(secondFilePath);

                        String outputFileString = null;
                        if (firstFile.exists()) {
                            outputFileString = firstFilePath + File.separator + iOSFileName;
                        } else if (secondFile.exists()) {
                            outputFileString = secondFilePath + File.separator + iOSFileName;
                        }

                        if (outputFileString != null) {
                            // Create an output stream to save the file
                            try (InputStream inputStream = connectionIOS.getInputStream();
                                 FileOutputStream fos = new FileOutputStream(outputFileString)) {

                                byte[] buffer = new byte[1024];
                                int bytesRead;
                                while ((bytesRead = inputStream.read(buffer)) != -1) {
                                    fos.write(buffer, 0, bytesRead);
                                }
                                System.out.println("File downloaded successfully to: " + outputFileString);
                            }
                        } else {
                            System.out.println("Not defined path for storing file.");
                        }
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    break;
                } else {
                    System.err.println("HTTP request failed with response code: " + responseCodeIOS);
                }
                break;
        }

        browser.close();
        playwright.close();
    }
}
