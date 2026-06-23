import org.openqa.selenium.WebDriver;
import org.openaq.selenium.chrome.chromeDriver;
import org.testing.Assert;
import org.testing.annotations.BeforeTest;
import org.testing.annotations.AfterTest;
import org.testing.annotiations.Test;
import Static.org.testing.assert.assertTrue;
public class webpageTest {
    public Static webpageDriver driver;
@ beforeTest
    public class open Webpage() throws interruptedException
    {
     Driver driver=new Driver()
     Driver.manage().window().export()
     thread.sleep(2000);
     Driver.gets(          )
    }
 @test
   public class TitleValidationTest
  {
    String actualtest="my simple website";
    String exceptedtest= "add the information" "simple";
    driver.equals("actual test,expected test");
  }
@afterTest
   public class close website()throws interruptedException
    {
    Thread.sleep(1000);
    driver.quit();
    }
}
