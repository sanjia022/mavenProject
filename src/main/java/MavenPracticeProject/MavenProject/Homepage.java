package MavenPracticeProject.MavenProject;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage {
	
	@FindBy(className ="lNPl8b" )
	WebElement searchfield;
	
	@FindBy(tagName ="a")
	List<WebElement> links;
	
	public void searchArea() {
		searchfield.sendKeys("bag");
	}
	
	public void countlinks() throws IOException {
		int countofLinks = links.size();
		System.out.println("The number of the links are" + countofLinks);
		
		for(int i=0; i< countofLinks; i++) {
		WebElement link = 	links.get(i);
		String linkValue = link.getAttribute("href");
			System.out.println(linkValue);
			verifyLinks(linkValue);
		}
		
	}
	
	public void verifyLinks(String link) throws IOException {
		URL url = new URL(link);
		HttpURLConnection h1 = (HttpURLConnection) url.openConnection();
		if(h1.getResponseCode() == 200) {
			System.out.println("It is a valid link and " + "The respond message is"  + h1.getResponseMessage());
		}
		else {
			System.out.println("It is not a valid link" + "The respond message is " + h1.getResponseMessage());
		}
	}
public Homepage(WebDriver driver ) {
	PageFactory.initElements(driver, this);
}
	

}
