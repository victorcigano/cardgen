package com.sinodal.CardGeneratorVictorNicolauNeto.controller;

import com.sinodal.CardGeneratorVictorNicolauNeto.model.Card;
import com.sinodal.CardGeneratorVictorNicolauNeto.model.CardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin/cards")
public class AdminController {

    private static final String ADMIN_PASS = "123";

    @Autowired
    private CardRepository repository;

    private void checkAdmin(String adminHeader, String userHeader) {
        if (userHeader == null || userHeader.isEmpty()) {
            throw new org.springframework.web.server.ResponseStatusException(HttpStatus.UNAUTHORIZED, "Missing registration");
        }
        if (adminHeader == null || !ADMIN_PASS.equals(adminHeader)) {
            throw new org.springframework.web.server.ResponseStatusException(HttpStatus.FORBIDDEN, "Admin password required");
        }
    }

    @GetMapping
    public List<Card> listar(@RequestHeader(value = "X-CG-ADMIN", required = false) String adminHeader,
                             @RequestHeader(value = "X-CG-USER", required = false) String userHeader) {
        checkAdmin(adminHeader, userHeader);
        return repository.findAll();
    }

    @DeleteMapping("/{numero}")
    public void remover(@PathVariable String numero,
                        @RequestHeader(value = "X-CG-ADMIN", required = false) String adminHeader,
                        @RequestHeader(value = "X-CG-USER", required = false) String userHeader) {
        checkAdmin(adminHeader, userHeader);
        if (!repository.existsById(numero)) {
            throw new org.springframework.web.server.ResponseStatusException(HttpStatus.NOT_FOUND, "Card not found");
        }
        repository.deleteById(numero);
    }

    @DeleteMapping
    public void removerTodos(@RequestHeader(value = "X-CG-ADMIN", required = false) String adminHeader,
                             @RequestHeader(value = "X-CG-USER", required = false) String userHeader) {
        checkAdmin(adminHeader, userHeader);
        repository.deleteAll();
    }
}
