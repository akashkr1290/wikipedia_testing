package Table_of_Contents;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

import LocaterManager.LocaterManager;

public class Expand_Section_With_Subsections_Test {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		EdgeDriver dr = new EdgeDriver();
		dr.manage().window().maximize();
		LocaterManager lm = new LocaterManager();

		dr.get(lm.getXpath("wikipedia_Url"));

		dr.findElement(By.xpath(lm.getXpath("SearchXpath"))).sendKeys("India");
		dr.findElement(By.xpath(lm.getXpath("searchButtonXpath"))).click();

		Thread.sleep(2000);

		dr.findElement(By.xpath(lm.getXpath("tocHistoryArrow_Xpath"))).click();

		Thread.sleep(1000);

		WebElement subList = dr.findElement(By.xpath(lm.getXpath("tocHistorySubList_Xpath")));

		if (subList.isDisplayed()) {
			System.out.println("Sub-sections : " + subList.getText());
			System.out.println("Sub-sections are displayed : Test Pass");
		} else {
			System.out.println("Test Failed : Sub-sections not displayed");
		}

		dr.quit();
	}

}
