package Business.AbstractFactory;

public class FactoryProvider {

    public enum FactoryType { PRODUCT, COMPOSITE_PRODUCT, SERVICE }

    public static AbstractFactory getFactory(FactoryType type) {
        switch (type) {
            case PRODUCT: return new ProductFactory();
            case COMPOSITE_PRODUCT: return new CompositeProductFactory();
            case SERVICE: return new ServiceFactory();
            default: return null;
        }
    }



}
