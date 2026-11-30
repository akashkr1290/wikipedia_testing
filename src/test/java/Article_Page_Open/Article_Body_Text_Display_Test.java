package Article_Page_Open;

import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;

import LocaterManager.LocaterManager;

public class Article_Body_Text_Display_Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		EdgeDriver dr = new EdgeDriver();
		
		LocaterManager lm = new LocaterManager();
		
		dr.get(lm.getXpath("google_Url"));
		dr.navigate().to(lm.getXpath("wikipedia_Url"));
		
		dr.findElement(By.xpath(lm.getXpath("SearchXpath"))).sendKeys("India");
		dr.findElement(By.xpath(lm.getXpath("searchButtonXpath"))).click();
		
		String body = dr.findElement(By.xpath(lm.getXpath("articleBodyXpath"))).getText();
		
		if (!body.isEmpty()) {
			System.out.println("Test Pass: Text is displayed");
		} else {
			System.out.println("Test Fail: Text is not displayed");
		}

		dr.quit();
	}

}
