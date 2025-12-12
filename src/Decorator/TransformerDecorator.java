package Decorator;

public abstract class TransformerDecorator implements DataTransformer {
    protected final DataTransformer next;

    public TransformerDecorator(DataTransformer next) {
        this.next = next;
    }
}
