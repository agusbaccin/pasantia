package com.pasantia.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.security.SecurityScheme.Type;
import io.swagger.v3.oas.models.Operation;
import io.swagger.v3.oas.models.PathItem;
import io.swagger.v3.oas.models.parameters.Parameter;
import io.swagger.v3.oas.models.responses.ApiResponse;
import io.swagger.v3.oas.models.responses.ApiResponses;
import io.swagger.v3.oas.models.Paths;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class SwaggerConfig {


    @Bean
    public OpenAPI customOpenAPI() {
        // Crear instancia de OpenAPI
        OpenAPI openAPI = new OpenAPI()
                .info(new Info().title("API de Usuarios y Tareas").version("1.0"))
                .addSecurityItem(new SecurityRequirement().addList("Bearer Token"))
                .components(new io.swagger.v3.oas.models.Components()
                        .addSecuritySchemes("Bearer Token", new SecurityScheme()
                                .type(Type.HTTP)
                                .scheme("bearer")
                                .in(SecurityScheme.In.HEADER)
                                .name("Authorization")));


        // Agregar paths
        addPaths(openAPI);
        return openAPI;
    }


    private void addPaths(OpenAPI openAPI) {
        Paths paths = new Paths();


        // Crear el endpoint de refresh token
        PathItem refreshTokenPath = new PathItem()
                .post(new Operation()
                        .summary("Refresh Token")
                        .description("Genera un nuevo JWT utilizando el refresh token.")
                        .addParametersItem(new Parameter()
                                .name("refreshToken")
                                .required(true)
                                .description("El token de refresco a utilizar para obtener un nuevo JWT.")
                                .in("query")) // Cambiar 'query' a 'header' si se envía en el encabezado
                        .responses(new ApiResponses()
                                .addApiResponse("200", new ApiResponse().description("Nuevo JWT generado."))
                                .addApiResponse("401", new ApiResponse().description("Refresh token inválido."))
                        )
                );


        // Agregar el endpoint a los paths
        paths.addPathItem("/auth/refresh", refreshTokenPath);
        openAPI.setPaths(paths);
    }
}