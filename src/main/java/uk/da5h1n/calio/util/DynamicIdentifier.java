package uk.da5h1n.calio.util;

import com.google.gson.JsonElement;
import com.mojang.serialization.DataResult;
import uk.da5h1n.calio.data.SerializableData;
import net.minecraft.IdentifierException;
import net.minecraft.resources.Identifier;

public final class DynamicIdentifier {

    public static final String DEFAULT_NAMESPACE = Identifier.DEFAULT_NAMESPACE;
    public static final char NAMESPACE_SEPARATOR = ':';

    private DynamicIdentifier() {
    }

    public static Identifier of(JsonElement jsonElement) {
        return parse(jsonElement.getAsString());
    }

    public static Identifier parse(String idString) {
        return fromNamespaceAndPath(idString, DEFAULT_NAMESPACE);
    }

    public static DataResult<Identifier> ofResult(String id) {
        return ofResult(id, DEFAULT_NAMESPACE);
    }

    public static DataResult<Identifier> ofResult(String id, String defaultNamespace) {

        try {
            return DataResult.success(fromNamespaceAndPath(id, defaultNamespace));
        }

        catch (Exception e) {
            return DataResult.error(e::getMessage);
        }

    }

    public static Identifier fromNamespaceAndPath(String idString, String defaultNamespace) {

        String[] namespaceAndPath = splitWithNamespace(idString, defaultNamespace);
        if (namespaceAndPath[0].contains("*")) {
            if (SerializableData.CURRENT_NAMESPACE != null) {
                namespaceAndPath[0] = namespaceAndPath[0].replace("*", SerializableData.CURRENT_NAMESPACE);
            } else {
                throw new IdentifierException("Identifiers may only contain '*' in its namespace in data loaders that support it.");
            }
        }

        if (namespaceAndPath[1].contains("*")) {
            if (SerializableData.CURRENT_PATH != null) {
                namespaceAndPath[1] = namespaceAndPath[1].replace("*", SerializableData.CURRENT_PATH);
            } else {
                throw new IdentifierException("Identifiers may only contain '*' in its path in data loaders that support it.");
            }
        }

        return Identifier.fromNamespaceAndPath(namespaceAndPath[0], namespaceAndPath[1]);

    }

    public static String[] splitWithNamespace(String idString, String defaultNamespace) {

        String[] namespaceAndPath = idString.split(String.valueOf(NAMESPACE_SEPARATOR));
        if (namespaceAndPath.length > 2) {
            throw new IdentifierException("Identifier \"" + idString + "\" must only have one \":\" separating its namespace and path.");
        }

        if (namespaceAndPath.length == 1) {
            return new String[]{defaultNamespace, namespaceAndPath[0]};
        }

        return namespaceAndPath;

    }

}