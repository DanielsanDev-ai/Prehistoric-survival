# Prehistoric Survival — v0.4.0

Minecraft Java **1.20.1** · Forge **47.3.0** · Java **17**

> ⚠️ **Estado de compilación:** la v0.4.0 todavía no está compilada ni probada dentro del juego en este entorno.
> Sí pasó `tools/check_project.py` sin errores (63 archivos Java, 160 JSON, 85 PNG y 82 OGG). Aquí no hay Gradle
> ni los jars de Minecraft/Forge, así que la compilación real debe confirmarse con GitHub Actions. Haz copia de tus
> mundos antes de probarla. Detalles y límites conocidos en `ESTADO.md`.

## Cómo obtener el .jar (igual que antes)
1. Sube **toda la carpeta** a tu repositorio de GitHub, sustituyendo los archivos (incluida la carpeta oculta `.github`).
2. Pestaña **Actions** → espera a que "Compilar mod" termine en verde.
3. Descarga el artefacto **prehistoric-survival-jar** → dentro está `prehistoricsurvival-0.4.0.jar`.
4. Cópialo a `mods` (quita antes el .jar de la v0.2.0). La actualización conserva los identificadores de las criaturas anteriores; aun así, haz copia de tus mundos antes de probarla.

## Guía de pruebas
| Qué probar | Cómo |
|---|---|
| **Libro-guía** | Al entrar al mundo recibes la **Guía del Explorador** (también en mundos ya creados, una sola vez). Clic derecho para abrirla. Si la pierdes: libro + cuero. |
| **Vista previa 3D del libro** | Índice → Criaturas → cualquier criatura: el modelo real se mueve con el ratón y cicla cría → adolescente → adulto → alfa. |
| **Dilophosaurus** | Creativo → huevo generador. En **supervivencia** acércate: despliega la gorguera y rechina; a media distancia **escupe veneno** (ralentización + ceguera, 10 s de recarga). |
| **Domesticar dilophosaurus (duelo)** | En **supervivencia**, con un **escudo**: acércate hasta que te ataque y, cuando escupa, mantén el escudo **levantado** mirando hacia él. Cada escupitajo bloqueado = +25% de respeto (se ve en la barra de acción); con 4 es tuyo (~20 s). |
| **Mascotas que no se atacan** | Doméstica 2 dinos, golpea a uno: los demás NO deben atacarlo. Prueba también que el veneno de tu dilo no te dañe. |
| **Sexo y etapa** | Mira a una criatura: ♂ azul / ♀ rosa, y [Cría]/[Adolescente]/[Adulto] en colores, junto al nombre. |
| **Cuerpos tendidos** | Deja que un raptor cace un dodo: cae con su animación y queda tumbado; el raptor lo come y el cuerpo se va encogiendo hasta desaparecer. |
| **Etapas de crecimiento** | Genera un T. rex bebé/adolescente: `/summon prehistoricsurvival:tyrannosaurus` y mira el libro; en la partida las crías salen de los huevos. Al cambiar de etapa hay una nube de polvo. |
| **Alfas** | Se ven con **"Alfa" dorado** en el nombre, púas/cuernos y brillo en la oscuridad. Para encontrarlos rápido baja `alphaChance` en `SpeciesData` de la especie. |
| **Nidos** | Fabrica nido de paja (2 palos+3 trigo), de barro (2 palos+3 barro) o montículo (2 troncos+6 barro). Pon un huevo encima: se hunde en la cavidad. |
| **Nidos salvajes** | ~30% de las hembras adultas que aparecen nuevas traen un nido con huevo. ¡La madre lo vigila! |
| **Incubación** | Solo en biomas cálidos o junto a hoguera/horno encendido; verás motas verdes, copos si hace frío y grietas. |
| **Cuidado parental** | La cría sigue a su madre; ataca a una cría y la madre acude. Roba un huevo y la madre te ataca. |
| **Triceratops** | En creativo usa su huevo generador; comprueba sus tres etapas, alimentación, domesticación, manadas, advertencia territorial y embestida defensiva. |
| **Huevo de Triceratops** | Cría dos adultos, recoge el huevo y comprueba que incuba en el montículo y eclosiona con el sistema existente. |
| **Yacimiento fósil** | Explora el mundo nuevo; usa pincel/herramienta paleontológica sobre depósitos y recoge las muestras. |
| **Campamento abandonado** | Busca la tienda, mesa paleontológica y barril; abre el barril y comprueba su botín. |
| **Cámara fósil** | Explora bajo tierra y comprueba que haya cámaras pequeñas con restos incrustados. |
| **Investigación** | Usa un fósil sin identificar en la mesa, registra las cinco partes anatómicas y consulta el progreso con la mano vacía. |
| **Esqueleto** | Reúne cráneo, vértebra, costilla, diente y hueso de extremidad; fabrica y coloca el esqueleto de Triceratops. |
| **Sonidos** | Compara bebé / adolescente / adulto / alfa de cada especie; los T. rex tienen pisadas propias. |

Consejo: en **creativo** los depredadores no te atacan.

## Ampliar el libro en futuras versiones
Cada página es un archivo `guide/entries/*.json` (ver `guide/README.txt` dentro de los recursos y `tools/guide_content.py`).

## Regenerar recursos / comprobar el proyecto
`python3 tools/generate_assets.py` (texturas, modelos, sonidos, idiomas, datos y libro) y
`python3 tools/check_project.py` (comprobaciones estáticas). Requieren Pillow, numpy, scipy y ffmpeg.
