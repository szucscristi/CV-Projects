
package com.pixelarchive.webservice.dto;

public class CompletionStat {
    private final String month; // format "YYYY-MM"
    private final Long   count;

    public CompletionStat(String month, Long count) {
        this.month = month;
        this.count = count;
    }
    public String getMonth() { return month; }
    public Long   getCount() { return count; }
}
