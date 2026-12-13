package com.kabeel.framework.utils;

import com.kabeel.framework.config.ConfigReader;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * Lightweight "screen recorder": takes a screenshot every 200 ms on a background thread,
 * then {@link VideoUtils} turns the frames into an .mp4. Used by base.BaseTest when recordVideo=true.
 */
public final class ScreenRecorderUtils {

    private ScreenRecorderUtils() {
    }

    public static String recordsDir() {
        return Paths.get(ConfigReader.outputDir(), "screen-records").toString();
    }

    public static ScreenRecorder start(WebDriver driver, String name) {
        ScreenRecorder recorder = new ScreenRecorder(driver, Paths.get(recordsDir(), name).toString());
        Thread thread = new Thread(recorder, "screen-recorder-" + name);
        thread.setDaemon(true);
        thread.start();
        recorder.setThread(thread);
        return recorder;
    }

    public static void stop(ScreenRecorder recorder) {
        if (recorder == null) return;
        recorder.stop();
        try {
            recorder.getThread().join();
            recorder.saveScreenshotsToDisk();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (IOException e) {
            Log.warn("Failed to save recording frames: " + e.getMessage());
        }
    }

    public static class ScreenRecorder implements Runnable {
        private final WebDriver driver;
        private final String folderPath;
        private final List<byte[]> screenshots = new ArrayList<>();
        private volatile boolean running = true;
        private Thread thread;

        public ScreenRecorder(WebDriver driver, String folderPath) {
            this.driver = driver;
            this.folderPath = folderPath;
            new File(folderPath).mkdirs();
        }

        public void setThread(Thread thread) {
            this.thread = thread;
        }

        public Thread getThread() {
            return thread;
        }

        public void stop() {
            running = false;
        }

        @Override
        public void run() {
            while (running) {
                try {
                    screenshots.add(((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES));
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                } catch (Exception ignored) {
                    // the page may be navigating; skip this frame
                }
            }
        }

        public void saveScreenshotsToDisk() throws IOException {
            int index = 0;
            for (byte[] screenshot : screenshots) {
                File dest = new File(folderPath, "pic" + String.format("%04d", index++) + ".png");
                try (FileOutputStream fos = new FileOutputStream(dest)) {
                    fos.write(screenshot);
                }
            }
        }
    }
}
