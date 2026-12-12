# Procesador de documentos adaptativo

Aplicación desarrollada en Java con un componente intercambiable que selecciona una estrategia de procesamiento según la latencia, la tasa de errores y el tamaño de los documentos.

El sistema permite utilizar tres estrategias:

- `FastStrategy`: implementada en Java.
- `SafeStrategy`: implementada en Java.
- `PreciseStrategy`: implementada en Scala 3.3.5.

Los plugins se cargan dinámicamente mediante Reflection, permitiendo intercambiar las estrategias de procesamiento.

## Versiones

- JDK 21
- Scala 3.3.5
- Maven Wrapper 3.9.9
- JUnit 5.10.2

## Comprobar el entorno

```bash
java -version
./mvnw -version
```

En Windows:

```powershell
java -version
.\mvnw.cmd -version
```

## Compilar, probar y ejecutar

Para compilar los módulos, ejecutar las pruebas e instalar los artefactos:

```bash
./mvnw clean install
```

Para ejecutar la aplicación:

```bash
./mvnw -pl launcher exec:java
```

En Windows:

```powershell
.\mvnw.cmd clean install
.\mvnw.cmd -pl launcher exec:java
```

Para ejecutar las pruebas y la verificación del proyecto:

```bash
./mvnw clean verify
```

Los reportes de cobertura se generan en los directorios `*/target/site/jacoco`, si la configuración de JaCoCo está habilitada.

## Configuración

1. Copiar el archivo `.env.example` y crear un archivo `.env`.
2. Configurar las variables de entorno:
   - `DB_URL`
   - `DB_USER`
   - `DB_PASS`
3. Configurar los plugins y los umbrales de procesamiento en `config/config.json`.

## Documentación

La documentación del proyecto se encuentra en:

- `docs/architecture.md`: descripción de la arquitectura del sistema.
- `docs/diagrams/`: diagramas de clases y secuencia.
- `Doxyfile`: archivo de configuración para Doxygen.

**Documentación adicional (opcional):**

Para generar documentación HTML del código fuente, se requiere tener Doxygen instalado y configurado en el PATH del sistema.

Una vez instalado, ejecutar:

```bash
doxygen Doxyfile
```

Los archivos HTML generados se almacenarán en `docs/doxygen`, según la configuración del archivo `Doxyfile`.

## Desarrollo individual

Proyecto desarrollado individualmente, incluyendo el diseño, implementación, integración y documentación de los módulos.

Los módulos que conforman el proyecto son:

| Módulo | Descripción |
|---|---|
| `plugin-api` | Define las interfaces y contratos de los plugins. |
| `adaptive-core` | Contiene el motor adaptativo y la carga dinámica de plugins. |
| `plugins-java` | Implementa las estrategias Fast y Safe en Java. |
| `plugins-scala` | Implementa la estrategia Precise en Scala. |
| `persistence` | Gestiona la persistencia y conexión con la base de datos. |
| `domain` | Contiene las entidades y reglas del dominio. |
| `launcher` | Permite iniciar y ejecutar la aplicación. |
