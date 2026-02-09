package MavenPracticeProject.MavenProject;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners(datafiles.ListenerLogic.class)
public class SearchFieldTest extends LaunchAndQuit{
	
	@Test( dataProvider= "data")
	public  void testAutosuggestion() {
		
		Homepage h1 = new Homepage(driver);
		h1.searchArea();
	}
	
	@DataProvider(name = "data")
	public Object[][] searchField() {
		return new Object[][] {{"table"},{"bag"}};
	}

}
