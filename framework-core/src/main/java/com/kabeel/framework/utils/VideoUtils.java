package com.kabeel.framework.utils;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;

/** Builds an .mp4 from the frames saved by {@link ScreenRecorderUtils}. Needs ffmpeg on PATH. */
public final class VideoUtils {

    private VideoUtils() {
    }

    public static void convertImagesToVideo(String name) {
        File folder = new File(ScreenRecorderUtils.recordsDir()).getAbsoluteFile();
        File frames = new File(folder, name);
        if (!frames.isDirectory()) {
            Log.warn("No frames to convert for recording: " + name);
            return;
        }
        try {
            ProcessBuilder builder = new ProcessBuilder(
                    "ffmpeg", "-y",
                    "-r", "5",
                    "-f", "image2",
                    "-i", new File(frames, "pic%04d.png").getPath(),
                    "-vf", "scale=trunc(iw/2)*2:trunc(ih/2)*2",
                    "-vcodec", "libx264",
                    "-crf", "25",
                    "-pix_fmt", "yuv420p",
                    new File(folder, name + ".mp4").getPath());
            builder.directory(folder);
            builder.redirectErrorStream(true);
            Process process = builder.start();
            try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()))) {
                while (reader.readLine() != null) {
                    // drain ffmpeg output so the process does not block
                }
            }
            int exitCode = process.waitFor();
            Log.info("ffmpeg finished for '" + name + "' with exit code " + exitCode);
        } catch (IOException e) {
            Log.warn("ffmpeg is not available, skipping video for '" + name + "': " + e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
