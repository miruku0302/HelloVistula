import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Timetable {

    private static final Pattern LESSON_PATTERN = Pattern.compile(
            "(?<day>MON|TUE|WED|THU|FRI) " +
                    "(?<sh>[01]\\d|2[0-3]):(?<sm>[0-5]\\d)-(?<eh>[01]\\d|2[0-3]):(?<em>[0-5]\\d) " +
                    "(?<room>\\d{3}) " +
                    "(?<subject>[A-Z][A-Za-z]+(?: [A-Za-z]+)*)");

    public static void main(String[] args) throws IOException {
        List<String> allLines = Files.readAllLines(Path.of("lessons.txt"), StandardCharsets.UTF_8);

        for (String line : allLines) {
            String verdict = isValidLesson(line) ? "VALID" : "INVALID";
            System.out.println(verdict + " : " + line);
        }
    }

    static boolean isValidLesson(String line) {
        Matcher matcher = LESSON_PATTERN.matcher(line);
        if (!matcher.matches()) {
            return false;
        }
        int startMinutes = toMinutes(matcher.group("sh"), matcher.group("sm"));
        int endMinutes = toMinutes(matcher.group("eh"), matcher.group("em"));
        return endMinutes > startMinutes;
    }

    static int toMinutes(String hours, String minutes) {
        return Integer.parseInt(hours) * 60 + Integer.parseInt(minutes);
    }
}