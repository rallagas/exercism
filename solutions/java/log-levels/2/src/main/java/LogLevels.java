public class LogLevels {
    private static String regex = "\\[|\\]"; 
     public static String message(String logLine) {
    	return logLine.split(":")[1].trim();
    }

    public static String logLevel(String logLine) {
    	return logLine.split(":")[0].trim().replaceAll(regex, "").toLowerCase();
    }

      public static String reformat(String logLine) {
        return LogLevels.message(logLine).concat(" ").concat("(").concat(LogLevels.logLevel(logLine).toLowerCase().concat(")"));
    }
}
