Proyecto Pasantía – Backend Spring Boot
Este proyecto es una aplicación backend desarrollada en Java 21 con Spring Boot 3.5.5 y MySQL, pensada para un portafolio de práctica.

Tecnologías
* Java 21
* Spring Boot 3.5.5
* Spring Security
* Spring Data JPA
* Springdoc OpenAPI (Swagger)
* JWT (JSON Web Tokens)
* MySQL

Configuración de la base de datos
La aplicación utiliza MySQL. Antes de ejecutar el proyecto, asegurate de tener MySQL corriendo y crear la base de datos:
* Nombre de la base de datos: pasantia\_db
* Usuario: root
* Contraseña: admin

El application.yml ya está configurado para crear la base de datos si no existe.

Usuario por defecto
Al ejecutar la aplicación, se crea automáticamente un usuario administrador:
* Username: admin
* Password: admin123
* Rol: ADMIN

Autenticación y tokens
El backend utiliza JWT con refresh token:
1. JWT principal (jwt)
   * Se usa para acceder a los endpoints protegidos.
   * Tiene duración corta (10 minutos).
2. Refresh token (refreshToken)
   * Se usa para generar un nuevo JWT sin volver a loguearse.
   * Tiene duración más larga (1 hora).

Flujo básico:
* El usuario hace login con /auth/login enviando username y password.
* Se devuelve un JSON con jwt y refreshToken.
* Cada llamada a los endpoints protegidos debe incluir el JWT en el header Authorization: Bearer <jwt>.
* Cuando el JWT expire, se puede usar el refreshToken en /auth/refresh para obtener un nuevo JWT.

Probar en Postman
1. Login con el usuario por defecto
* Método: POST
* URL: http://localhost:8080/auth/login
* Body (JSON):
{
"username": "admin",
"password": "admin123"
}
* Respuesta esperada:
{
"jwt": "<token\_principal>",
"refreshToken": "<token\_refresh>"
}

2. Usar el JWT para acceder a endpoints protegidos
* Ejemplo: obtener todos los usuarios
* Método: GET
* URL: http://localhost:8080/api/v1/usuarios
* Headers: Authorization: Bearer <jwt>
* Respuesta esperada: lista de usuarios.

3. Renovar JWT con refresh token (opcional)
* Método: POST
* URL: http://localhost:8080/auth/refresh
* Body (JSON):
{
"refreshToken": "<refresh\_token\_obtenido>"
}
* Respuesta: un nuevo JWT para seguir accediendo a la API.
