//import org.openqa.selenium.Dimension;
//import org.openqa.selenium.Point;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
//
//import java.util.Scanner;
//
//
//public class BrowserlaunchingFirstTime{
//    public static void main(String[] args) throws InterruptedException {
//
////        Scanner sc = new Scanner(System.in);
////        System.out.println("Enter Browser Name: ");
////        String browser = sc.nextLine();
////        WebDriver driver = null;
////        if (browser.equals("Chrome")){
////            driver = new ChromeDriver();
////            driver.getTitle();
//////            driver.getCurrentUrl();
//////            Thread.sleep(5000);
////            driver.close();
////        }else {
////            System.out.println("Only Chrome is Available");
////        }
////        sc.close();
//
////        WebDriver driver = new ChromeDriver();
////        //enter the link
////        driver.get("https://www.instagram.com/");
////
////        //to get the title current web page
////        String currPage = driver.getTitle();
////        System.out.println(currPage);
////
////        //to get the current web page url
////        String url = driver.getCurrentUrl();
////        System.out.println(url);
////        Thread.sleep(2000);
////        driver.close();
//
//        WebDriver driver = new ChromeDriver();
//        driver.manage().deleteAllCookies();
//
//        //to set the size of the window
//        Dimension d = new Dimension(500,500);
//        driver.manage().window().setSize(d);
//        Thread.sleep(2000);
//
//        //to set the position of the curr chrome window
//        Point p = new Point(350,150);
//        driver.manage().window().setPosition(p);
//        Thread.sleep(2000);
//        driver.close();
//    }
//}
