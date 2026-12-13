package com.kabeel.framework.listeners;

import com.kabeel.framework.config.ConfigReader;
import org.testng.ISuite;
import org.testng.ISuiteListener;

import java.nio.file.Paths;

import static com.kabeel.framework.utils.FileUtilsCustom.cleanAllureResults;
import static com.kabeel.framework.utils.FileUtilsCustom.cleanFolderContents;

/** Cleans the previous run's results once, before the suite starts. */
public class SuiteListener implements ISuiteListener {

    @Override
    public void onStart(ISuite suite) {
        cleanAllureResults();
        cleanFolderContents(Paths.get(ConfigReader.outputDir(), "screen-records").toString());
        cleanFolderContents(Paths.get(ConfigReader.outputDir(), "screenshots").toString());
    }
}
