**PROGRAMACIÓN DISTRIBUIDA** 
Ejecutar app Java en terminal:
- java -Dquarkus.http.port=8072 -jar app-authors/build/quarkus-app/quarkus-run.jar

Para matar un Servicio:
- ps fax|grep 8072 (busca los servicios que usan el puerto 8072)
- kill -9 28428 (Elimina el proceso con ID 28428)

**BALANCEADOR CLIENTE**
Ejecutar consul:
- ./consul agent -dev (En la carpeta del consul)
- http://127.0.0.1:8500

**BALANCEADOR SERVIDOR**
**Balanceador Estático**
Caddy Linux:
- ./caddy_linux_amd64 --version
- chmod +x caddy_linux_amd64 (Otorgar permiso de ejecucion al archivo)
- ./caddy_linux_amd64 validate --config Caddyfile (Verificar el archivo)
- ./caddy_linux_amd64 run --config Caddyfile (Ejecutar)
- http://localhost:9090/app-books/books

**Balanceador Dinámico Traefik**

- ./traefik -api.insecure=true (Levantar servidor, se debe configurar en el archivo que no use el puerto 8080 para ejecutar sin sudo) 

**CREAR IMAGEN DOCKER**
- docker build -f src/main/docker/Dockerfile.jvm -t app-authors .
- Donde -f es el archivo dockerfile, -t Un tag para reconocer la app, . es el directorio a descubrir
- docker run --rm --name app-authors1 app-authors (--rm se elimine la imagen cuando acabe la ejecución)
- docker compose up (Con -d se ejecuta en background)