package chat;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TimestampDecorator extends MessageDecorator {

    private final DateTimeFormatter formatter;

    public TimestampDecorator(Message wrapped) {
        this(wrapped, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }

    public TimestampDecorator(Message wrapped, DateTimeFormatter formatter) {
        super(wrapped);
        this.formatter = formatter;
    }

    @Override
    public String getText() {
        String t = wrapped.getText();
        String ts = LocalDateTime.now().format(formatter);
        return String.format("[%s] %s", ts, t);
    }
}
