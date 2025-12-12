package Decorator;

import StrategyANDfactory.Event;

public class TransformerFactory {

    public DataTransformer build(Event e) {
        DataTransformer t = new BaseTransformer();

        if (e.isEncrypt()) {
            t = new EncryptDecorator(t);
        }
        if (e.isCompress()) {
            t = new CompressDecorator(t);
        }
        if (e.isAddMetadata()) {
            t = new MetadataDecorator(t);
        }

        return t;
    }
}
