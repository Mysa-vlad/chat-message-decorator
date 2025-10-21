package chat;

public class CompressionDecorator extends MessageDecorator {

    public CompressionDecorator(Message wrapped) {
        super(wrapped);
    }

    @Override
    public String getText() {
        String original = wrapped.getText();
        if (original == null) return null;
        String compressed = original.trim().replaceAll("\s+", " ");
        return compressed;
    }
}
