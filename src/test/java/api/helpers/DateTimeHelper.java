package api.helpers;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateTimeHelper {
    private static String dateTimeRequestPattern = "yyyy-MM-dd'T'HH:mm";

    private DateTimeHelper() {}

    public static String getCurrentDateTime() {
        LocalDateTime dateTime = LocalDateTime.now()
                .withMinute(0);
        return dateTime.format(DateTimeFormatter.ofPattern(dateTimeRequestPattern));
    }
}
