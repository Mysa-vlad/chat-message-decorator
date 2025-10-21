package chat;

public abstract class MessageDecorator implements Message {
    protected final Message wrapped;

    public MessageDecorator(Message wrapped) {
        this.wrapped = wrapped;
    }

    @Override
    public abstract String getText();
}
