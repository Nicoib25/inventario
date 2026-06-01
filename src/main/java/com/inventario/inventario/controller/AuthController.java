package com.inventario.inventario.controller;

import com.inventario.inventario.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    @Autowired
    private UsuarioService usuarioService;

    @PostMapping("/login")
    public Map<String, Object> login(@RequestBody Map<String, String> credenciales) {
        String username = credenciales.get("username");
        String password = credenciales.get("password");

        boolean exito = usuarioService.login(username, password);

        if (exito) {
            return Map.of("success", true, "mensaje", "Login correcto");
        } else {
            return Map.of("success", false, "mensaje", "Usuario o contraseña incorrectos");
        }
    }
}