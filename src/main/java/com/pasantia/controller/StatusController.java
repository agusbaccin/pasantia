package com.pasantia.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.*;
import org.springframework.web.bind.annotation.*;


@CrossOrigin(origins = "http://localhost:3000", methods = {RequestMethod.GET})
@RestController
public class StatusController {


    @Operation(summary = "Obtener el estado de la aplicación",
            description = "Este endpoint devuelve el estado actual de la aplicación. Este método es público y se puede acceder sin una API Key.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Estado recuperado correctamente"),
            @ApiResponse(responseCode = "500", description = "Error interno del servidor")
    })
    @GetMapping("/status")
    public String status() {
        return "Funcionando correctamente";
    }
}
