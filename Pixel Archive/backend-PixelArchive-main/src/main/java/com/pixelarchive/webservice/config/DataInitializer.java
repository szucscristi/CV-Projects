/*package com.pixelarchive.webservice.config;

import com.pixelarchive.webservice.dto.CreatorDetailDTO;
import com.pixelarchive.webservice.dto.CreatorPageDTO;
import com.pixelarchive.webservice.dto.CreatorSummaryDTO;
import com.pixelarchive.webservice.entity.Creator;
import com.pixelarchive.webservice.repository.CreatorRepository;
import com.pixelarchive.webservice.service.impl.RawgService;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class DataInitializer {

    private final RawgService rawg;
    private final CreatorRepository creators;

    public DataInitializer(RawgService rawg, CreatorRepository creators) {
        this.rawg = rawg;
        this.creators = creators;
    }

    @PostConstruct
    @Transactional
    public void initCreators() {
        int page = 1;
        int pageSize = 50;

        while (true) {
            CreatorPageDTO pageDto = rawg.fetchCreators(page, pageSize);
            if (pageDto.getResults().isEmpty()) {
                break;
            }

            for (CreatorSummaryDTO sum : pageDto.getResults()) {
                Creator entity = creators.findById(sum.getId())
                        .orElseGet(() -> {
                            Creator c = new Creator();
                            c.setId(sum.getId());
                            return c;
                        });

                // populate summary fields
                entity.setName(sum.getName());
                entity.setSlug(sum.getSlug());
                entity.setImage(sum.getImage());
                entity.setImageBackground(sum.getImage_background());
                entity.setGamesCount(sum.getGames_count());

                // fetch full details
                CreatorDetailDTO det = rawg.fetchCreatorDetails(sum.getId());
                entity.setDescription(det.getDescription());
                entity.setReviewsCount(det.getReviewsCount());
                entity.setRating(det.getRating());
                entity.setRatingTop(det.getRatingTop());
                entity.setUpdated(det.getUpdated()); // LocalDateTime

                creators.save(entity);
            }

            if (pageDto.getNext() == null) {
                break;
            }
            page++;
        }
    }
}
*/