# Procesador de documentos adaptativo

Aplicacion Java 21 con un componente intercambiable: la regla elegida segun latencia, errores y tamano decide si procesa
`FastStrategy` (Java), `SafeStrategy` (Java) o `PreciseStrategy` (Scala 3.3.x). Los plugins se cargan con Reflection.

## Versiones
JDK 21 - Scala 3.3.5 - Maven Wrapper 3.9.x - JUnit 5.10.2. Todos los integrantes usan Java 21.

## Comprobar entorno
```
java -version
./mvnw -version        # Windows: mvnw.cmd -version
```

## Compilar, probar y ejecutar
```
./mvnw clean install   # compila, prueba y deja los modulos disponibles
./mvnw -pl launcher exec:java
# Windows: mvnw.cmd clean install  /  mvnw.cmd -pl launcher exec:java
```
`./mvnw clean verify` tambien ejecuta pruebas y cobertura (reportes en `*/target/site/jacoco`).

## Configuracion
1. Copiar `.env.example` a `.env` (no se sube a GitHub).
2. Exportar las variables (`DB_URL`, `DB_USER`, `DB_PASS`) antes de ejecutar.
3. Los plugins y umbrales estan en `config/config.json`.

## Documentacion
`docs/architecture.md`, `docs/diagrams/`, y `doxygen Doxyfile` genera HTML en `docs/doxygen`.

## Equipo y reparto
| Integrante | Modulos |
|---|---|
| A | plugin-api, adaptive-core |
| B | plugins-java |
| C | plugins-scala |
| D | persistence, launcher, docs |
