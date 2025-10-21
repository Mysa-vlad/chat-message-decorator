package chat;

public class SimpleMessage implements Message {
    private final String text;

    public SimpleMessage(String text) {
        this.text = text;
    }

    @Override
    public String getText() {
        return text;
    }
}
