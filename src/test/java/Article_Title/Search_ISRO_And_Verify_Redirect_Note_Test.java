package Article_Title;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

import LocaterManager.LocaterManager;

public class Search_ISRO_And_Verify_Redirect_Note_Test {

	public static void main(String[] args) throws InterruptedException {

		EdgeDriver dr = new EdgeDriver();
		LocaterManager lm = new LocaterManager();

		dr.get(lm.getXpath("google_Url"));
		dr.navigate().to(lm.getXpath("wikipedia_Url"));

		dr.findElement(By.xpath(lm.getXpath("SearchXpath"))).sendKeys("Bombay");
		dr.findElement(By.xpath(lm.getXpath("searchButtonXpath"))).click();

		Thread.sleep(2000);

		List<WebElement> redirectMsg = dr.findElements(By.xpath("//*[contains(text(),'Redirected from')]"));

		if (!redirectMsg.isEmpty() && redirectMsg.get(0).isDisplayed()) {
			String text = redirectMsg.get(0).getText();
			System.out.println("Message : " + text);

			if (text.contains("Redirected from Bombay")) {
				System.out.println("'(Redirected from Bombay)' is displayed : Test Pass");
			} else {
				System.out.println("Test Failed : Found '" + text + "'");
			}
		} else {
			System.out.println("Test Failed : Redirect message not displayed");
		}

		dr.quit();
	}
}