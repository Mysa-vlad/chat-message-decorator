package chat;

import java.util.Base64;

public class EncryptionDecorator extends MessageDecorator {

    public EncryptionDecorator(Message wrapped) {
        super(wrapped);
    }

    @Override
    public String getText() {
        String t = wrapped.getText();
        if (t == null) return null;
        return Base64.getEncoder().encodeToString(t.getBytes());
    }
}
