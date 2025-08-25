
package com.pixelarchive.webservice.controller;

import com.pixelarchive.webservice.dto.GameDTO;
import com.pixelarchive.webservice.service.GameService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/games")
@CrossOrigin(origins = "*")
public class GameController {

    private final GameService service;

    public GameController(GameService service) {
        this.service = service;
    }

    /** LIST + SEARCH + SORT */
    @GetMapping("/trending")
    public List<GameDTO> trending(
            @RequestParam(defaultValue = "12") int size,
            @RequestParam(defaultValue = "1")  int page,
            @RequestParam(required = false)    String ordering,
            @RequestParam(required = false)    String search
    ) {
        return service.getTrendingGames(size, page, ordering, search);
    }

    /** READ joc simplu */
    @GetMapping("/{id}")
    public ResponseEntity<GameDTO> getGame(@PathVariable Long id) {
        GameDTO dto = service.getGameById(id);
        return dto != null
                ? ResponseEntity.ok(dto)
                : ResponseEntity.notFound().build();
    }

    /** CREATE joc (admin) */
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GameDTO create(@RequestBody GameDTO dto) {
        return service.createGame(dto);
    }

    /** UPDATE joc (admin) */
    @PutMapping("/{id}")
    public ResponseEntity<GameDTO> update(
            @PathVariable Long id,
            @RequestBody GameDTO dto
    ) {
        dto.setId(id);
        GameDTO updated = service.updateGame(dto);
        return ResponseEntity.ok(updated);
    }

    /** DELETE joc (admin) */
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.deleteGame(id);
    }
}
