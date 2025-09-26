package demo.wrappers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Wrappers {
    /*
     * Write your selenium wrappers here
     */
    public static boolean getProductRatings(WebDriver driver) {
        List<WebElement> ratingsList = new ArrayList<>();
        ratingsList = driver.findElements(By.xpath("//div[@class= 'XQDdHH' and text()<='4.1']"));
        int count = ratingsList.size();
        System.out.println("Number of products with ratings less than or equal to 4.1: " + count);
        return true;
    }

    public static boolean printTittleAndDiscount(WebDriver driver) {
        List<WebElement> itemListWithDiscount = new ArrayList<>();
        itemListWithDiscount = driver.findElements(By.xpath("//div[@class='UkUFwK']"));
        Map<String, Integer> titleDiscountMap = new HashMap<>();

        for (WebElement item : itemListWithDiscount) {
            String discountText = item.getText().trim();
            discountText = discountText.replaceAll("[^0-9]", "");
            int discountPercentage = Integer.parseInt(discountText);
            if (discountPercentage > 17) {
                WebElement tittle = driver.findElement(
                        By.xpath("//div[@class='UkUFwK']//ancestor::div[@class='yKfJKb row']//div[@class='KzDlHZ']"));
                titleDiscountMap.put(tittle.getText(), discountPercentage);
            }
        }
        for (Map.Entry<String, Integer> entry : titleDiscountMap.entrySet()) {
            System.out.println("Title: " + entry.getKey() + ", Discount: " + entry.getValue() + "%");
        }
        return true;
    }

    public static boolean printTitleAndImageURL(WebDriver driver) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        System.out.println("explicit wait created");

        List<WebElement> itemListwithReviews = new ArrayList<>();
        // itemListwithReviews = wait
        // .until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.className("slAVV4")));//xpath("//div[@class='slAVV4']")));

        itemListwithReviews = driver.findElements(By.className("slAVV4"));
        Thread.sleep(3000);

        System.out.println("got the list of coffee mugs");

        List<Map<String, String>> productList = new ArrayList<>();
        //for (WebElement item : itemListwithReviews) {
        for (int i = 0; i < itemListwithReviews.size(); i++) {
        
            WebElement item = driver.findElements(By.className("slAVV4")).get(i);
        
            String tittle = item.findElement(By.xpath(".//a[@class='wjcEIp']")).getText();
            System.out.println(i + ". " + tittle );

            String imageURL = item.findElement(By.xpath(".//img[@class='DByuf4']")).getAttribute("src");
            System.out.println(i + ". " + imageURL);

            String reviewsText = item.findElement(By.xpath(".//span[@class='Wphh3N']")).getText();
            int reviewsCount = Integer.parseInt(reviewsText.replaceAll("[^0-9]", ""));
            System.out.println(i + ". " + reviewsCount);

            Map<String, String> tittleReviewsMap = new HashMap<>();
            tittleReviewsMap.put("tittle", tittle);
            tittleReviewsMap.put("imageURL", imageURL);
            tittleReviewsMap.put("reviewsCount", String.valueOf(reviewsCount));

            productList.add(tittleReviewsMap);
            Thread.sleep(1000);
        }

        Collections.sort(productList, new Comparator<Map<String, String>>() {
            @Override
            public int compare(Map<String, String> p1, Map<String, String> p2) {
                int reviews1 = Integer.parseInt(p1.get("reviewsCount"));
                int reviews2 = Integer.parseInt(p2.get("reviewsCount"));
                return Integer.compare(reviews2, reviews1); // Descending order
            }
        });

        for (int i = 0; i < Math.min(5, productList.size()); i++) {
            Map<String, String> product = productList.get(i);
            System.out.println("Title: " + product.get("tittle") + ", Image URL: " + product.get("imageURL"));

        }
        return true;
    }
}
