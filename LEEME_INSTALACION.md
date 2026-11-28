# Prehistoric Survival — v0.4.0

Minecraft Java **1.20.1** · Forge **47.3.0** · Java **17**

> ⚠️ **Estado de compilación:** la v0.4.0 tiene validación estática correcta, pero aún no está compilada ni probada
> dentro de Minecraft. GitHub Actions debe confirmar la compilación. Detalles y límites en `ESTADO.md`.

## Cómo obtener el .jar (igual que antes)
1. Sube **toda la carpeta** a tu repositorio de GitHub, sustituyendo los archivos (incluida la carpeta oculta `.github`).
2. Pestaña **Actions** → espera a que "Compilar mod" termine en verde.
3. Descarga el artefacto **prehistoric-survival-jar** → dentro está `prehistoricsurvival-0.4.0.jar`.
4. Haz una copia de seguridad de tu mundo y reemplaza cualquier `.jar` anterior de Prehistoric Survival por este archivo en `mods` (no dejes dos versiones del mismo mod). Los campos añadidos son opcionales y no reemplazan los datos existentes; aun así, prueba primero con una copia del mundo.

## Guía de pruebas
| Qué probar | Cómo |
|---|---|
| **Aliados domesticados** | Domestica dos dinosaurios y prueba a golpear accidentalmente a uno: tus dinosaurios domesticados no deben reconocerse como enemigos ni dañarse entre sí. |
| **Libro-guía** | Al entrar al mundo recibes la **Guía del Explorador** (también en mundos ya creados, una sola vez). Clic derecho para abrirla. Si la pierdes: libro + cuero. |
| **Vista previa 3D del libro** | Índice → Criaturas → cualquier criatura: el modelo real se mueve con el ratón y cicla cría → adolescente → adulto → alfa. |
| **Dilophosaurus** | Creativo → huevo generador. En **supervivencia** acércate: despliega la gorguera y rechina; a media distancia **escupe veneno** (ralentización + ceguera, 10 s de recarga). |
| **Domesticar dilophosaurus** | Agáchate y ofrece pescado crudo con clic derecho. Debes mantenerte agachado; son cuatro ofrecimientos separados por 10 segundos a nivel 1. Cada uno despliega su gorguera y reproduce su cascabeleo. Si te acercas de pie, desconfía. |
| **Etapas de crecimiento** | Genera un T. rex bebé/adolescente: `/summon prehistoricsurvival:tyrannosaurus` y mira el libro; en la partida las crías salen de los huevos. Al cambiar de etapa hay una nube de polvo. |
| **Identificación** | Sobre cada dinosaurio, el nombre conserva su especie, nivel y vida, e incorpora ♂ o ♀ y Cría, Juvenil o Adulto. Los alfas mantienen su etiqueta dorada. |
| **Cadáveres** | Cuando un carnívoro del mod mata una criatura, primero termina la animación de muerte y después aparece el cuerpo tumbado con el modelo y textura de la presa. El depredador se acerca y come; el cuerpo se retira al terminar o pasados 60 segundos. |
| **Alfas** | Se ven con **"Alfa" dorado** en el nombre, púas/cuernos y brillo en la oscuridad. Para encontrarlos rápido baja `alphaChance` en `SpeciesData` de la especie. |
| **Nidos** | Fabrica nido de paja (2 palos+3 trigo), de barro (2 palos+3 barro) o montículo (2 troncos+6 barro). Pon un huevo encima: se hunde en la cavidad. |
| **Nidos salvajes** | ~30% de las hembras adultas que aparecen nuevas traen un nido con huevo. ¡La madre lo vigila! |
| **Incubación** | Solo en biomas cálidos o junto a hoguera/horno encendido; verás motas verdes, copos si hace frío y grietas. |
| **Cuidado parental** | La cría sigue a su madre; ataca a una cría y la madre acude. Roba un huevo y la madre te ataca. |
| **Sonidos** | Compara bebé / adolescente / adulto / alfa de cada especie; los T. rex tienen pisadas propias. |

Consejo: en **creativo** los depredadores no te atacan.

## Ampliar el libro en futuras versiones
Cada página es un archivo `guide/entries/*.json` (ver `guide/README.txt` dentro de los recursos y `tools/guide_content.py`).

## Regenerar recursos / comprobar el proyecto
`python3 tools/generate_assets.py` (texturas, modelos, sonidos, idiomas, datos y libro) y
`python3 tools/check_project.py` (comprobaciones estáticas). Requieren Pillow, numpy, scipy y ffmpeg.
