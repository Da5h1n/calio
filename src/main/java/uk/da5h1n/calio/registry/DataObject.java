package uk.da5h1n.calio.registry;

public interface DataObject<T extends DataObject<T>> {

    DataObjectFactory<T> getFactory();
}
