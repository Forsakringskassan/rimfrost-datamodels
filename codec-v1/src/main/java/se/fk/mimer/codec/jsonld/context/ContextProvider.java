package se.fk.mimer.codec.jsonld.context;

import java.util.Map;

/**
 * Provider för JSON-LD contexts ({@code @context})
 */
public interface ContextProvider
{

    /**
     * Returnerar contexts.
     */
    Map<String, String> contexts();
}
