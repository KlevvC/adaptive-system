# Arquitectura

Aplicacion Java 21 que procesa documentos (resumen y palabras clave) con tres plugins intercambiables.
Flujo: entrada -> monitor -> regla -> plugin (Reflection) -> resultado -> registro (JDBC).

## Modulos
| Modulo | Responsabilidad | Depende de |
|---|---|---|
| plugin-api | `Strategy`, `Context`, `Result` | - |
| domain | entidades, `Rule`, `AbstractRule`, reglas, `AppConfig` | plugin-api |
| adaptive-core | `Monitor`, `StrategySelector`, `PluginLoader`, `AdaptiveEngine` | domain |
| plugins-java | `FastStrategy`, `SafeStrategy` | domain |
| plugins-scala | `PreciseStrategy` (Scala 3.3.x) | domain |
| persistence | JDBC, JSON | domain |
| launcher | `Main`, ensamblaje | todos |

## Metricas y reglas
- Metricas: latencia media y tasa de error (ventana deslizante).
- Regla 1 (`ErrorRateRule`): tasa de error > 0.2 -> `safe`.
- Regla 2 (`LatencyRule`): latencia > 500 ms o tamano > 200000 -> `fast`.
- Por defecto: `precise`.

## Escenarios
1. Documento pequeno, sistema sano -> `precise` (Scala).
2. Documento de mas de 200000 caracteres -> `fast`.
3. Racha de errores -> `safe`.

## Reflection
`PluginLoader` lee los nombres de clase desde `config/config.json`, usa `Class.forName`, valida con
`Strategy.class.isAssignableFrom`, construye con el constructor sin argumentos y rechaza ids duplicados.
La lista del JSON actua como lista blanca.

## Diagramas
Ver `docs/diagrams/class-diagram.mmd` y `sequence-diagram.mmd` (Mermaid, GitHub los renderiza al pegarlos en un bloque ```mermaid).
