package com.airtribe.meditrack.interfaces;

public interface Searchable {
    /**
     * Searches for an entity based on a query string.
     * @param query The search term (name, ID, or other attribute)
     * @return true if the entity matches the query
     */
    boolean search(String query);
}