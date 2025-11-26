# Persistencia y Configuración de Keycloak para TPBackend

Este proyecto utiliza Keycloak (imagen `quay.io/keycloak/keycloak:24.0`) levantado en modo desarrollo con importación automática del realm `TPBackend` para evitar tener que recrear realms y secrets cada vez que se hace `docker compose up`.

## ¿Qué se hizo?
1. Se agregó volumen persistente `keycloak_data` en `docker-compose.yml` para mantener la base de datos interna y configuraciones.
2. Se agregó carpeta `./keycloak/realms` montada en `/opt/keycloak/data/import` y se usa el comando `start-dev --import-realm`.
3. Se creó el archivo `keycloak/realms/TPBackend-realm.json` con el realm, roles y el cliente `api-gateway` con un secret estable.
4. Se robusteció el converter de roles para tolerar tokens sin `realm_access`.
5. Se actualizaron reglas de seguridad en el API Gateway (`SecurityConfig.java`).

## Roles definidos
- CLIENTE
- OPERADOR
- TRANSPORTISTA
- ADMINISTRADOR

## Endpoints protegidos (API Gateway)
| Endpoint | Método | Roles |
|----------|--------|-------|
| /api/solicitudes/solicitud | POST | CLIENTE |
| /api/solicitudes/solicitud/asignar | POST | OPERADOR, ADMINISTRADOR |
| /api/solicitudes/container/state/** | GET | CLIENTE, OPERADOR, ADMINISTRADOR |
| /api/solicitudes/route/tentativas | POST | OPERADOR, ADMINISTRADOR |
| /api/solicitudes/tramos/asignar-camion | PUT | OPERADOR, ADMINISTRADOR |
| /api/solicitudes/tramos/inicio/** | PUT | TRANSPORTISTA |
| /api/solicitudes/tramos/fin | PUT | TRANSPORTISTA |
| /api/solicitudes/container/pendientes | GET | OPERADOR, ADMINISTRADOR |
| /api/camiones/camion/ocupar/** | PATCH | TRANSPORTISTA, OPERADOR, ADMINISTRADOR |
| /api/camiones/camion/liberar/** | PATCH | TRANSPORTISTA, OPERADOR, ADMINISTRADOR |
| Otros | * | Autenticado (cualquier rol) |

## Uso de importación del realm
La primera vez que se levanta el stack:
```powershell
docker compose up -d --build
```
Keycloak importará el JSON. Si ya existe el realm en la base embebida (persistida en el volumen) no lo sobreescribe, simplemente lo ignora.

Si cambiás el archivo y querés forzar la actualización, tenés dos opciones:
1. Eliminar sólo el realm desde la UI de Keycloak y reiniciar el contenedor.
2. Borrar el volumen (perderás todo):
```powershell
docker compose down -v
```
Luego levantar de nuevo.

## Exportar el realm existente
Si configuraste cosas manualmente y querés exportar
```powershell
docker exec -it contenedores-stack-keycloak-1 /opt/keycloak/bin/kc.sh export --realm TPBackend --file /opt/keycloak/data/import/TPBackend-realm.json
```
Luego copia el archivo al host si hiciera falta.

## Rotación y manejo del secret
El secret del cliente `api-gateway` está fijado en el JSON (`CHANGE_ME_STATIC_SECRET_123`). Cambialo por un secret seguro y guarda ese valor en las propiedades de Spring (por ejemplo en `application.yml` o como variable de entorno `SPRING_SECURITY_OAUTH2_CLIENT_REGISTRATION_*` si usás flujos tipo OAuth2 client). Como es un cliente confidencial se puede usar para obtener tokens vía password/client_credentials.

## Pruebas rápidas con curl (ejemplos)
1. Obtener token (flujo password grant; asumimos usuario con rol CLIENTE):
```powershell
curl -X POST "http://localhost:8081/realms/TPBackend/protocol/openid-connect/token" -H "Content-Type: application/x-www-form-urlencoded" -d "client_id=api-gateway" -d "client_secret=CHANGE_ME_STATIC_SECRET_123" -d "grant_type=password" -d "username=usuario_cliente" -d "password=SU_PASS" | ConvertFrom-Json
```
2. Usar token en endpoint protegido:
```powershell
$token = (curl -X POST "http://localhost:8081/realms/TPBackend/protocol/openid-connect/token" -H "Content-Type: application/x-www-form-urlencoded" -d "client_id=api-gateway" -d "client_secret=CHANGE_ME_STATIC_SECRET_123" -d "grant_type=password" -d "username=usuario_cliente" -d "password=SU_PASS" | ConvertFrom-Json).access_token
curl -H "Authorization: Bearer $token" http://localhost:8080/api/solicitudes/container/state/1
```
3. Intento de acceso sin rol adecuado debería devolver 403.

## Notas
- Para compositar roles (ej. ADMINISTRADOR contenga OPERADOR) podrías definir roles composite en Keycloak y simplificar reglas a `hasRole("OPERADOR")` si ADMINISTRADOR incluye OPERADOR.
- El converter actual lee `realm_access.roles`; si cambias a roles de cliente (`resource_access`) adáptalo.

## Próximos pasos sugeridos
- Añadir verificación automática de roles en tests de integración WebFlux.
- Externalizar el secret a un `.env` o a un gestor de secretos.
- Agregar política de password y verificación de email en Keycloak.

