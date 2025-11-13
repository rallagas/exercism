public class LogLevels {
    private static String regex = "\\[|\\]"; 
     public static String message(String logLine) {
    	return logLine.split(":")[1].trim();
    }

    public static String logLevel(String logLine) {
    	return logLine.split(":")[0].trim().replaceAll(regex, "").toLowerCase();
    }

    public static String reformat(String logLine) {
        String ret = logLine.split(":")[0].replaceFirst(regex,"(").replaceAll(regex, ")");
        ret = LogLevels.message(logLine).concat(" ").concat(ret.toLowerCase());
        return ret;
    }
}
