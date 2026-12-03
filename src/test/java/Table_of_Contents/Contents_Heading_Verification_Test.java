package Table_of_Contents;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

import LocaterManager.LocaterManager;

public class Contents_Heading_Verification_Test {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		EdgeDriver dr = new EdgeDriver();
		LocaterManager lm = new LocaterManager();
		
		dr.manage().window().maximize();
		
		dr.get(lm.getXpath("google_Url"));
		dr.navigate().to(lm.getXpath("wikipedia_Url"));
		
		dr.findElement(By.xpath(lm.getXpath("SearchXpath"))).sendKeys("India");
		dr.findElement(By.xpath(lm.getXpath("searchButtonXpath"))).click();
		
		Thread.sleep(2000);
		
		WebElement toc = dr.findElement(By.xpath(lm.getXpath("tocContents_Xpath")));
		
		
		if(toc.isDisplayed()) {
			System.out.println("toc Text : "+toc.getText());
			System.out.println("'Contents' is displayed at toc : test Pass ");
		} else {
			System.out.println("Test failed : Contents Not displayed.");
			
		}
		
		dr.quit();
		
		
		
	}

}
