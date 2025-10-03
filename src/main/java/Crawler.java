import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

public class Crawler {
    private static Set<String> set = new HashSet<>();
    private static int maxLevel = 2;
    private static List<String[]> list = new ArrayList<>();

    private static void crawl(String url, int depth){
        if(!url.startsWith("http://") && !url.startsWith("https://")){      // if link is invalid we don;t accept it
            System.err.println("Invalid link");
            return;
        }

        if(depth > maxLevel || set.contains(url)){                  //if our depth exceeds max level or url is already present in set
            return;
        }

        set.add(url);
        Document document = retrieveHTML(url);
        if(document != null){

            extractProductData(document);
            Elements link = document.select("a[href]");
            for(Element links : link){
                String nextUrl = links.absUrl("href");
                if(!nextUrl.isEmpty() && !set.contains(nextUrl)){
                    crawl(nextUrl, depth + 1);
                }
            }
        }
    }

    public static void main(String[] args) {
        String url = "https://www.scrapingcourse.com/ecommerce/";
        crawl(url, 1);
        exportToCsv();
    }

    private static Document retrieveHTML(String url) {
        try {
            Document doc = Jsoup.connect(url)
                    .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64)")
                    .get();
            return doc;
        } catch (IOException e) {
            System.err.println("Unable to fetch HTML of: " + url);
        }
        return null;
    }

    private static void extractProductData(Document document) {
        Elements products = document.select("li.product");
        for (Element product : products) {
            String productName = product.select(".product-name").text();
            String price = product.select(".product-price").text();
            String imageUrl = product.select(".product-image").attr("src");
            list.add(new String[]{productName, price, imageUrl});
        }
    }

    private static void exportToCsv() {
        try (FileWriter writer = new FileWriter("product_data.csv")) {
            writer.append("Product Name,Price,Image URL\n");
            for (String[] row : list) {
                writer.append(String.join(",", row));
                writer.append("\n");
            }
            System.out.println("Data saved to " + "product_data.csv");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


}
