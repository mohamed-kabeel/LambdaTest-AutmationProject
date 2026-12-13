package listener;

import config.ConfigReader;
import org.testng.ISuite;
import org.testng.ISuiteListener;

import java.nio.file.Paths;

import static utilities.FileUtilsCustom.cleanAllureResults;
import static utilities.FileUtilsCustom.cleanFolderContents;

/** Cleans the previous run's results once, before the suite starts. */
public class SuiteListener implements ISuiteListener {

    @Override
    public void onStart(ISuite suite) {
        cleanAllureResults();
        cleanFolderContents(Paths.get(ConfigReader.outputDir(), "screen-records").toString());
        cleanFolderContents(Paths.get(ConfigReader.outputDir(), "screenshots").toString());
    }
}
