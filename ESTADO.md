# Estado del proyecto — v0.4.0

Última actualización: 30-nov-2026.

## v0.4.0 — revisión de calidad de recursos (segunda pasada)

### Correcciones de modelos, texturas y audio
* Triceratops: modelo propio revisado con cuerpo más ancho, hombros elevados, cráneo y pico más definidos, gola amplia con borde, tres cuernos afinados, patas columnares con pezuñas y cola segmentada. Cría, juvenil y adulto tienen siluetas diferenciadas.
* Atlas UV del Triceratops reconstruido a 128×128 con regiones separadas para cuerpo, vientre, cabeza, pico, gola, borde óseo, patas, pezuñas, cola y cuernos. Variantes bosque/tierra/piedra, dimorfismo sutil y alfa dorado con capa luminosa selectiva.
* Iconos paleontológicos rehechos a 32×32 con siluetas reconocibles, contorno, sombras y luces: cráneo, vértebra, costilla, diente, hueso de extremidad, fragmento, fósil sin identificar, pincel y herramienta.
* Texturas de depósito fósil, mesa paleontológica y exhibición ósea rehechas con más detalle. La mesa ahora tiene modelo 3D con tablero, patas, faldones y superficie de investigación; el esqueleto decorativo tiene una composición ósea más legible.
* Triceratops deja de reutilizar sonidos de Ravager/vaca. Tiene un banco propio de 20 OGG sintetizados: llamadas ambientales, alfa, advertencia, ataque, daño, muerte, pisadas y vocalizaciones de cría. Son audio original sintetizado, no grabaciones reales.
* Los generadores `voices.py` y `data_gen.py` incluyen Triceratops, sus subtítulos, botín y hábitat; el validador ahora comprueba sus variantes de textura.
* Campamento paleontológico rehecho con tienda de lona sobre postes, zona de trabajo, mesa, atril, barril con botín, fogata, faroles y muestras óseas. El yacimiento superficial ahora tiene una excavación más amplia y restos expuestos.
* Alcance de esta pasada: se rehacen los recursos introducidos por la 0.4.0 (Triceratops y paleontología). Los cuatro dinosaurios heredados de la 0.3.1 conservan sus modelos, texturas y bancos de sonido anteriores para no cambiar a ciegas contenido ya existente.

## v0.4.0 — cambios funcionales implementados en el código fuente

### Triceratops
* Nueva entidad `triceratops`, con registro de atributos, spawn egg, aparición natural en bosques, llanuras y sabanas.
* Modelo 3D propio con grupos separados para cría, juvenil y adulto; gola ósea, dos cuernos frontales, cuerno nasal, cuatro patas y cola animada.
* Texturas originales para tres variantes de color, macho/hembra y alfa.
* Herbívoro: pasta césped, sigue a su grupo, puede reproducirse y poner huevos usando los sistemas existentes.
* Domesticación por comida (trigo, zanahoria, manzana, remolacha y rodaja de melón).
* Responde a quien lo ataca; los adultos pueden reaccionar cuando atacan a sus crías.
* Huevo, incubación y eclosión integrados en el bloque de huevos existente (nuevo tipo `kind=4`).
* Añadido a la lista de presas grandes para que el T. rex pueda cazarlo.
* Nido preferido: montículo.

### Paleontología y estructuras
* Tres `Feature` de worldgen registrados y añadidos mediante biome modifiers:
  * `fossil_site`: pequeños yacimientos superficiales con depósitos excavables y huesos.
  * `paleontologist_camp`: tienda, mesa paleontológica, fogata, huesos y barril con botín.
  * `fossil_cave`: cámara subterránea excavada en piedra con depósitos y huesos.
* Nuevo bloque `fossil_deposit`, con botín aleatorio de fósiles sin identificar, fragmentos, cráneos, vértebras, costillas, dientes y huesos de extremidad.
* Herramientas `fossil_brush` y `paleontology_tool`, que aceleran la extracción de depósitos y tienen durabilidad.
* `research_table`: al usar fósiles sin identificar, los convierte en una pieza anatómica aleatoria; al entregar piezas, registra la colección en los datos persistentes del jugador. La mano vacía muestra el progreso.
* Cinco categorías anatómicas registrables: cráneo, vértebra, costilla, diente y hueso de extremidad.
* Receta para reconstruir y colocar un bloque decorativo de esqueleto de Triceratops.
* Añadidos botín de campamento y receta para las herramientas y la mesa.

### Libro de supervivencia
* Añadidas entradas para Triceratops y paleontología, además de novedades 0.4.0.
* Actualizada la portada con versión 0.4.0 y cinco criaturas.
* Actualizado `tools/guide_content.py` para que las nuevas páginas no se pierdan al regenerar el libro.

## Verificación de v0.4.0

* `tools/check_project.py`: **sin errores** tras la segunda pasada (63 archivos Java, 160 JSON, 85 PNG y 102 OGG).
* Sintaxis de `tools/guide_content.py` y `tools/check_project.py`: validada.
* JSON de recursos, modelos, texturas referenciadas, idiomas, recetas, loot tables, entidades, bloques y variantes de huevo: comprobados por el validador del proyecto.
* **Compilación Forge: NO verificada.** Este entorno no tiene Gradle ni el wrapper (`gradlew`) y no contiene los jars de Minecraft/Forge. La compilación real debe confirmarse con GitHub Actions.
* **Prueba dentro del juego: NO realizada.** Deben probarse en Minecraft el render/UV del Triceratops, el volumen de sus sonidos, su IA, el spawn, la mesa 3D y la generación de las tres estructuras.

## Límites conocidos de la v0.4.0 (sin disimular)

* El esqueleto reconstruido es un bloque decorativo de una sola pieza, no un esqueleto de tamaño real montado en múltiples bloques.
* Los fósiles representan partes anatómicas genéricas; la mesa identifica el tipo de hueso, pero todavía no determina científicamente a qué especie perteneció.
* Las cámaras fósiles son cavidades generadas por un `Feature`, no estructuras grandes con plantillas y salas múltiples.
* Los sonidos del Triceratops son síntesis procedural original; no son grabaciones de animales reales y deben escucharse/equilibrarse dentro del juego.
* La embestida usa el ataque cuerpo a cuerpo base; aún no tiene una animación o habilidad de carga independiente.
* El sistema de investigación registra el progreso del jugador, pero todavía no desbloquea páginas ocultas del libro.
* Las estructuras y la entidad requieren pruebas de generación y equilibrio en un mundo real.

## Estado heredado de v0.3.1

La versión base contenía cuatro criaturas (dodo, velociraptor, T. rex y dilophosaurus), libro-guía, crecimiento por etapas, alfas, domesticación, nidos, huevos, incubación, reproducción, cuidado parental, caza y territorio. La v0.4.0 añade contenido sobre esa base y conserva los identificadores existentes.

## Historial de verificación anterior

* **v0.1.0 y v0.2.0**: compiladas por el director creativo en GitHub Actions; la v0.1.0 además probada en juego.
* **v0.3.0**: se había validado sintaxis y recursos con las herramientas del proyecto, pero no se había confirmado la compilación Forge ni el comportamiento dentro del juego.
* **v0.3.1**: añadió mascotas aliadas, domesticación del Dilophosaurus por duelo con escudo, sexo/etapa en el nombre y cuerpos de presas visibles; no se había probado en juego.

