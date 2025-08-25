
package com.pixelarchive.webservice.controller;

import com.pixelarchive.webservice.dto.GameDetailDTO;
import com.pixelarchive.webservice.service.GameService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/games/{gameId}/detail")
@CrossOrigin(origins = "*")
public class GameDetailController {

    private final GameService service;

    public GameDetailController(GameService service) {
        this.service = service;
    }

    /** READ detalii joc */
    @GetMapping
    public ResponseEntity<GameDetailDTO> read(@PathVariable Long gameId) {
        GameDetailDTO dto = service.getGameDetails(gameId);
        return dto != null
                ? ResponseEntity.ok(dto)
                : ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    /** CREATE detalii (admin) */
    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<GameDetailDTO> create(
            @PathVariable Long gameId,
            @RequestBody GameDetailDTO dto
    ) {
        dto.setId(gameId);
        GameDetailDTO created = service.createGameDetail(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /** UPDATE detalii (admin) */
    @PutMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<GameDetailDTO> update(
            @PathVariable Long gameId,
            @RequestBody GameDetailDTO dto
    ) {
        dto.setId(gameId);
        GameDetailDTO updated = service.updateGameDetail(gameId, dto);
        return ResponseEntity.ok(updated);
    }

    /** DELETE detalii (admin) */
    @DeleteMapping
    @PreAuthorize("hasRole('ADMIN')")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long gameId) {
        service.deleteGameDetail(gameId);
    }
}
