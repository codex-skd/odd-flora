# Changelog

## 0.0.0-beta.3 (Fabric 1.21.1)

- Nuevas opciones de frecuencia por planta en la sección `worldgen` de `config/odd_flora.json` (`<planta>Rarity`): un intento cada N chunks; 0 la desactiva. Los ficheros de configuración antiguos se completan solos.
- Los tótems salen unas cuatro veces menos por defecto (de 1 de cada 6 chunks a 1 de cada 24).
- Atrapamoscas, rocío de sol, planta jarra, mandrágora y flor apestosa se generan en la superficie, con 1 de cada 32 chunks. Antes elegían una altura al azar y casi no aparecían.

## 0.0.0-beta.2 (Fabric 1.21.1)

- El JAR incluye ahora `LICENSE` y `NOTICE` en `META-INF`.
- `NOTICE` corregido: indica la versión y el loader de esta línea y enlaza el código público del mod original.
- Nueva opción de configuración `snifferPlantsEnabled` (desactivada por defecto) para que el Sniffer pueda desenterrar las plantas del mod, con probabilidad `snifferPlantChance` (0.25) y lista editable en la etiqueta de objetos `odd_flora:sniffer_plants`.

## 0.0.0-beta.1 (Fabric 1.21.1)

- Primera beta de la línea Fabric 1.21.1, adaptada desde la línea NeoForge 1.21.1: siete plantas, árbol sandbox con tótems, bomba de semillas, mandrágora, generación en el mundo y pestaña creativa propia. Requiere Fabric API y GeckoLib 4.9.6.
- Traducciones a 12 idiomas además del inglés, con el nombre real del árbol sandbox (*Hura crepitans*).
- Las hojas del árbol sandbox vuelven a soltar brotes y palos. Antes se soltaban siempre a sí mismas, con cualquier herramienta, porque la condición de Toque de seda usaba el formato antiguo y se ignoraba.
