# CORPAYS Backend (Spring Boot)

API REST para el catálogo de muebles en melamina de **CORPAYS**, carrito de compras y procesamiento de pedidos con múltiples medios de pago (`TARJETA`, `YAPE_PLIN`, `TRANSFERENCIA`, `CONTRAENTREGA`).

## Endpoints
- `GET /api/muebles?categoria=Tocadores` — Lista muebles (opcionalmente filtrados por categoría).
- `POST /api/pedidos/checkout` — Calcula subtotal, envío (`S/ 0` desde `S/ 800`, caso contrario `S/ 45`) y registra el pedido.
- `GET /api/pedidos/{codigo}` — Consulta un pedido generado.

## Despliegue en Render.com
- **Runtime:** Java / Maven
- **Build Command:** `mvn clean package -DskipTests`
- **Start Command:** `java -jar target/tienda-corpays-1.0.0.jar`
- **Environment Variables:** `ALLOWED_ORIGINS` con las URLs permitidas de tu frontend.
