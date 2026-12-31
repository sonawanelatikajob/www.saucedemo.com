package tests;

import Base.FinishPage;
import Utils.DownloadUtility;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.Map;
import java.util.Set;

public class FinishTest extends CheckOutTest {
    @Test(groups = "finish", dependsOnGroups = "checkout")
    public void finishTest()
    {
        Map<String, Long> existingFiles =
                DownloadUtility.getExistingFiles();
            new FinishPage(driver).finish();
        Assert.assertTrue(
                DownloadUtility.isFileDownloaded(existingFiles),
                "File is not downloaded");

    }

}
