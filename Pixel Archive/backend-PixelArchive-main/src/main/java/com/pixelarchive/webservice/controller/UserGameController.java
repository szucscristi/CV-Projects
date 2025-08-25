
package com.pixelarchive.webservice.controller;

import com.pixelarchive.webservice.dto.GameDTO;
import com.pixelarchive.webservice.dto.UserGameRequest;
import com.pixelarchive.webservice.model.GameStatus;
import com.pixelarchive.webservice.service.UserGameService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/users/{username}/games")
@CrossOrigin(origins = "*")
public class UserGameController {

    private final UserGameService service;

    public UserGameController(UserGameService service) {
        this.service = service;
    }

    private void checkPrincipal(String username, Principal principal) {
        if (principal == null || !principal.getName().equals(username)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Nu poți accesa resursa altui user");
        }
    }

    @PostMapping
    public ResponseEntity<Void> add(
            @PathVariable String username,
            @RequestBody UserGameRequest req,
            Principal principal
    ) {
        checkPrincipal(username, principal);
        GameStatus status = GameStatus.valueOf(req.getStatus().toUpperCase());
        service.addToList(username, req.getGameId(), status);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping("/{gameId}")
    public ResponseEntity<Void> remove(
            @PathVariable String username,
            @PathVariable Long gameId,
            @RequestParam String status,
            Principal principal
    ) {
        checkPrincipal(username, principal);
        GameStatus gs = GameStatus.valueOf(status.toUpperCase());
        service.removeFromList(username, gameId, gs);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public List<GameDTO> list(
            @PathVariable String username,
            @RequestParam String status,
            Principal principal
    ) {
        checkPrincipal(username, principal);
        GameStatus gs = GameStatus.valueOf(status.toUpperCase());
        return service.getList(username, gs);
    }
}
