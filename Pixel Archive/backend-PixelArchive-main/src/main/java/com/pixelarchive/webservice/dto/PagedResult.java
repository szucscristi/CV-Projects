
package com.pixelarchive.webservice.dto;

import java.util.List;

public class PagedResult<T> {
    private List<T> results;
    private boolean next;

    public PagedResult() {}

    public PagedResult(List<T> results, boolean next) {
        this.results = results;
        this.next = next;
    }

    public List<T> getResults() { return results; }
    public void setResults(List<T> results) { this.results = results; }
    public boolean isNext() { return next; }
    public void setNext(boolean next) { this.next = next; }
}
