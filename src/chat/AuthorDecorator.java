package chat;

public class AuthorDecorator extends MessageDecorator {

    private final String authorFullName;

    public AuthorDecorator(Message wrapped, String authorFullName) {
        super(wrapped);
        this.authorFullName = authorFullName;
    }

    @Override
    public String getText() {
        String t = wrapped.getText();
        return String.format("%s — %s", t, authorFullName);
    }
}
