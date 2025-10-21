import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TimestampDecorator extends MessageDecorator
{
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("[yyyy-MM-dd HH:mm:ss]");

    public TimestampDecorator(Message message)
    {
        super(message);
    }

    @Override
    public String getContent()
    {
        String baseContent = super.getContent();
        String timestamp = LocalDateTime.now().format(FORMATTER);
        return timestamp + " " + baseContent;
    }
}