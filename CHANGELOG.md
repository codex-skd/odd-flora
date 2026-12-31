# Changelog

## 0.0.0-beta.4 (Forge 1.21.1)

- Nuevas opciones de frecuencia por planta en la sección `worldgen` de `config/odd_flora-common.toml` (`<planta>Rarity`): un intento cada N chunks; 0 la desactiva.
- Los tótems salen unas cuatro veces menos por defecto (de 1 de cada 6 chunks a 1 de cada 24).
- Atrapamoscas, rocío de sol, planta jarra, mandrágora y flor apestosa se generan en la superficie, con 1 de cada 32 chunks. Antes elegían una altura al azar y casi no aparecían.

## 0.0.0-beta.3 (Forge 1.21.1)

- El JAR incluye ahora `LICENSE` y `NOTICE` en `META-INF`.
- `NOTICE` corregido: indica la versión y el loader de esta línea y enlaza el código público del mod original.
- Nueva opción de configuración `snifferPlantsEnabled` (desactivada por defecto) para que el Sniffer pueda desenterrar las plantas del mod, con probabilidad `snifferPlantChance` (0.25) y lista editable en la etiqueta de objetos `odd_flora:sniffer_plants`.

## 0.0.0-beta.2 (Forge 1.21.1)

- Traducciones: «Sandbox» pasa al nombre real del árbol (*Hura crepitans*: jabillo, sablier, hura, assacu…) en 11 idiomas, y «Pitfall Plant» se corrige en alemán, japonés y coreano.
- Las hojas del árbol sandbox vuelven a soltar brotes y palos. Antes se soltaban siempre a sí mismas, con cualquier herramienta, porque la condición de Toque de seda usaba el formato antiguo y se ignoraba.

## 0.0.0-beta.1 (Forge 1.21.1)

- Esqueleto inicial del proyecto: estructura Gradle (ForgeGradle 6, Parchment 2024.11.17), clase principal `OddFlora` (`com.skd.oddflora`), `mods.toml` con dependencia obligatoria de GeckoLib 4.9.6, docs internas y ficheros de CurseForge. Sin contenido de juego.
- Port del contenido de Broglis Plants 1.1: siete plantas (atrapamoscas, rocío de sol, planta trampa, raíz de mandrágora, flor apestosa, lirio gigante y árbol sandbox con tótems), bomba de semillas y entidades con GeckoLib.
- Generación en el mundo (features y biome modifiers) y traducciones a 12 idiomas.
