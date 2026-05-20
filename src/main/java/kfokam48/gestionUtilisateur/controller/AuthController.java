package kfokam48.gestionUtilisateur.controller;

import kfokam48.gestionUtilisateur.dto.LoginRequestDTO;
import kfokam48.gestionUtilisateur.dto.AuthResponseDTO;
import kfokam48.gestionUtilisateur.config.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Authentication", description = "Endpoints pour l'authentification")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    @Operation(summary = "Authentifier un utilisateur", description = "Connecte un utilisateur et retourne un token JWT")
    public ResponseEntity<AuthResponseDTO> authenticate(@Valid @RequestBody LoginRequestDTO loginRequest) {
        return ResponseEntity.ok(authService.authenticate(loginRequest));
    }
}