package com.kabeel.framework.utils;

import io.qameta.allure.Allure;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Logging facade: writes to log4j (console + test-outputs/logs) and attaches the message to the Allure report.
 * Usage: {@code Log.info("Opening login page");}
 */
public final class Log {

    private Log() {
    }

    private static Logger logger() {
        // [0]=getStackTrace, [1]=logger(), [2]=Log.info/..., [3]=caller
        StackTraceElement caller = Thread.currentThread().getStackTrace()[3];
        return LogManager.getLogger(caller.getClassName());
    }

    public static void trace(String message) {
        logger().trace(message);
    }

    public static void debug(String message) {
        logger().debug(message);
    }

    public static void info(String message) {
        logger().info(message);
        attach(message);
    }

    public static void warn(String message) {
        logger().warn(message);
        attach(message);
    }

    public static void error(String message) {
        logger().error(message);
        attach(message);
    }

    private static void attach(String message) {
        try {
            Allure.addAttachment("log", message);
        } catch (RuntimeException ignored) {
            // no Allure test running (e.g. called from a listener before the test starts)
        }
    }
}
