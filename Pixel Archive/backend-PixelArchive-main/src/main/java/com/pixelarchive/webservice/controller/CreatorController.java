
package com.pixelarchive.webservice.controller;

import com.pixelarchive.webservice.dto.CreatorDTO;
import com.pixelarchive.webservice.dto.GameDTO;
import com.pixelarchive.webservice.dto.PagedResult;
import com.pixelarchive.webservice.service.CreatorService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/creators")
@CrossOrigin(origins = "*")
public class CreatorController {

    private final CreatorService service;

    public CreatorController(CreatorService service) {
        this.service = service;
    }

    @GetMapping
    public PagedResult<CreatorDTO> listAll(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "14") int size,
            @RequestParam(required = false) String search
    ) {
        return service.findAllPaged(page, size, search);
    }

    @GetMapping("/{id}")
    public CreatorDTO getById(@PathVariable Long id) {
        return service.findById(id);
    }

    @GetMapping("/{id}/games")
    public List<GameDTO> getGamesByCreator(
            @PathVariable Long id,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "24") int size,
            @RequestParam(required = false) String ordering
    ) {
        return service.findGamesByCreator(id, page, size, ordering);
    }
}
