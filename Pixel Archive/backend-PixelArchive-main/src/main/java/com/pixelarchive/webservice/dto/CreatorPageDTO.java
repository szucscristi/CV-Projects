
package com.pixelarchive.webservice.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter @Setter
public class CreatorPageDTO {
    private int count;
    private String next;
    private String previous;
    private List<CreatorSummaryDTO> results;
}