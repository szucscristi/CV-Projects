
package com.pixelarchive.webservice.mapper;

import com.pixelarchive.webservice.dto.ReviewDTO;
import com.pixelarchive.webservice.entity.Review;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ReviewMapper {
    // doar conversia entity -> DTO
    ReviewDTO toDto(Review r);
}
