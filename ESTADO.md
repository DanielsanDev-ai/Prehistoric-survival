# Estado del proyecto — v0.4.0

Última actualización: 27-nov-2026.

## Verificación (lo que SÍ y lo que NO)
* **v0.1.0 y v0.2.0**: compiladas por el director creativo en GitHub Actions; la v0.1.0 además probada en juego.
* **v0.3.0**: código fuente recibido y revisado; el estado de compilación indicado en el historial se mantiene.
* **v0.4.0 — comprobado aquí (real)**
  * `tools/check_project.py` termina sin errores: 54 archivos Java, 112 JSON, 62 texturas y 82 sonidos; referencias internas y recursos existentes validados.
  * Se conservaron los registradores, modelos, texturas, sonidos, libro, huevos, nidos y datos previos; los nuevos campos de cadáver son opcionales al cargar partidas antiguas.
  * Se revisó la API documentada de Forge 1.20.1 para los eventos de renderizado y tick usados por el sistema de cadáveres.
  * La copia visual permanece oculta durante los 20 ticks de la animación de muerte original; después se muestra tumbada y conserva el tipo/modelo/textura de la presa.
* **v0.4.0 — NO comprobado todavía**
  * **Compilación Forge**: no hay Gradle instalado ni caché de Minecraft/Forge en este entorno. No puedo afirmar que compile. La validación final debe hacerla GitHub Actions.
  * **Prueba en juego**: todavía debe verificarse que el cuerpo clonado se vea tumbado en distintas criaturas, que el giro se vea correcto a distintos ángulos y que la navegación/consumo se comporte bien en servidor y cliente.
  * La interacción con entidades de otros mods puede variar: si una entidad no se puede recrear desde NBT, conserva sus drops normales y no se crea el cuerpo clonado.

## Implementado
**Libro-guía**: portada y páginas con arte propio, índice por secciones, 29 entradas, paginación automática, vista previa
3D con ciclo de etapas, marca NUEVO, entrega única al primer inicio, receta (libro + cuero). Ampliable con JSON.
**Criaturas (4)**: dodo, velociraptor, T. rex, dilophosaurus, cada una con 3 etapas (modelos propios), alfa, dimorfismo,
3 colores × macho/hembra, sonidos propios, método de domesticación y recurso único:

| | Dodo | Velociraptor | T. rex | Dilophosaurus |
|---|---|---|---|---|
| Tamaño real | ~1 m | cadera ~0,5 m | cadera ~3 m | cadera ~1 m |
| Domesticación | comida | sigilo | sedación | gorguera + pescado agachado |
| Recurso | pluma | garra | diente | glándula de veneno |
| Nido preferido | paja | barro | montículo | barro |
| Habilidad | planea | caza en manada | rugido, territorio | veneno (ralentiza+ciega) |

**Sistemas**: crecimiento continuo y etapas, alfas (armadura, resistencia, brillo, voz, esencia), nidos (3), huevos (4 + 3
fases), incubación con calor/nido/efectos, eclosión con genética, cuidado parental, nidos salvajes, caza y territorio.

## Pendiente / límites (sin disimular)
* **Rediseño**: es una mejora real de los terópodos (más piezas, escamas, plumas, S-curve), pero sigue siendo estilo bloque
  de Minecraft. **El dodo no se rediseñó** (solo se le añadió adolescente y cresta de alfa).
* **Cambio de etapa**: el tamaño crece de forma continua, pero el modelo cambia de golpe al cambiar de etapa (cría →
  adolescente → adulto); se disimula con una nube de polvo. No hay transición intermedia entre modelos.
* **Sonidos**: mejor técnica (formantes, rugosidad, reverb) pero siguen siendo síntesis, no grabaciones; puede que alguno
  siga sonando artificial. Si quieres sonidos más reales hace falta aportar grabaciones con licencia.
* **Libro**: los textos están en español; en inglés solo hay títulos (el resto cae al español).
* **Efectos de incubación**: partículas y sonidos; el huevo no "tiembla" (requeriría un renderizador de bloque propio).
* **Nidos salvajes**: se crean al aparecer una hembra nueva (30%), no son estructuras de generación de mundo.
* **Padres**: siguen, defienden y vigilan el nido; todavía no cazan ni traen comida a las crías.
* **Dilophosaurus**: el domesticado escupe contra los objetivos de su dueño, pero aún no hay montura ni control manual de la habilidad.
* Sigue pendiente: 8 especies más, monturas y habilidades, cadáveres con daños visuales por consumo, utilidad de los
  recursos, trofeos, construcciones y barra de vida gráfica.

## Mantenimiento del libro
Cuando cambie un valor del juego (`SpeciesData`, recetas, tiempos), actualiza la entrada de `tools/guide_content.py` que lo
menciona y vuelve a ejecutar `python3 tools/generate_assets.py`.
