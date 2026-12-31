package Utils;

import java.io.File;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Locale;

import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.FluentWait;

public class DownloadUtility {

    private static final File folder = new File(
            System.getProperty("user.home"), "Downloads");

    public static Map<String, Long> getExistingFiles() {

        Map<String, Long> existingFiles = new HashMap<>();

        System.out.println("Download folder: "
                + folder.getAbsolutePath());

        File[] files = folder.listFiles();

        if (files != null) {

            for (File file : files) {

                if (file.isFile()) {

                    existingFiles.put(
                            file.getName(),
                            file.lastModified());
                }
            }
        }

        return existingFiles;
    }

    public static boolean isFileDownloaded(
            Map<String, Long> existingFiles) {

        try {

            return new FluentWait<>(folder)
                    .withTimeout(Duration.ofSeconds(10))
                    .pollingEvery(Duration.ofMillis(500))
                    .until(f -> {

                        File[] files = f.listFiles();

                        if (files != null) {

                            for (File file : files) {

                                String name = file.getName()
                                        .toLowerCase(Locale.ROOT);

                                if (file.isFile()
                                        && name.endsWith(".pdf")

                                        && file.length() > 0
                                        && (!existingFiles.containsKey(file.getName())|| file.lastModified() >existingFiles.get(
                                                file.getName()))) {

                                    System.out.println(
                                            "File downloaded: "
                                                    + file.getName());

                                    return true;
                                }
                            }
                        }

                        return false;
                    });

        } catch (TimeoutException e) {

            System.out.println(
                    "No new file downloaded within 10 seconds.");

            return false;
        }
    }
}