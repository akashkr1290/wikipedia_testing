package Article_Title;

import org.openqa.selenium.By;
import org.openqa.selenium.edge.EdgeDriver;

import LocaterManager.LocaterManager;

public class Search_AT_T_Article_Test {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		EdgeDriver dr = new EdgeDriver();
		
		LocaterManager lm = new LocaterManager();
		
		dr.get(lm.getXpath("google_Url"));
		dr.navigate().to(lm.getXpath("wikipedia_Url"));
		
		dr.findElement(By.xpath(lm.getXpath("SearchXpath"))).sendKeys("AT&T");
		dr.findElement(By.xpath(lm.getXpath("searchButtonXpath"))).click();
		
		Thread.sleep(2000);
		
		String Text = dr.findElement(By.xpath(lm.getXpath("articletitle_Xpath"))).getText();
		
		System.out.println(Text);
		
		if(Text.equals("AT&T")) {
			System.out.println("Article Name is AT&T : Test Pass");
		} else {
			System.out.println("Test failed");
		}
		
		dr.quit();
	}

}
