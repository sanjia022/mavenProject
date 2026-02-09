package MavenPracticeProject.MavenProject;

import java.io.IOException;

import org.testng.annotations.Test;

public class LinkCountTest extends LaunchAndQuit{
	
	@Test
	public void testLinkCount() throws IOException {
		Homepage h1 = new Homepage(driver);
		h1.countlinks();
		
	}

}
