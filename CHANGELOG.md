# Changelog

## 0.3.1
Arreglado
- **Las mascotas ya no se atacan entre sí.** Al golpear a una (aunque fuera por error), las demás la atacaban porque la
  meta "defender al dueño" no distinguía a las otras mascotas del mismo dueño. Ahora ninguna mascota elige como objetivo
  a su dueño ni a otra mascota suya (dinos, lobos, gatos, caballos domesticados…), no se hacen daño entre sí y el veneno
  del dilophosaurus domesticado no daña a su dueño ni a sus mascotas.

Nuevo
- **Domesticación del dilophosaurus rediseñada: duelo de valentía.** Se acaba el pescado cada 2,5 minutos. Ahora hay que
  plantarle cara con un escudo levantado y bloquear sus escupitajos: cada bloqueo da +25% de respeto (4 a nivel 1) y el
  duelo dura ~20 s. El pescado crudo queda solo para curarlo. Un dilophosaurus salvaje escupe a un jugador cada 5 s.
- **Sexo y etapa visibles** sobre cada criatura: ♂ azul (macho) / ♀ rosa (hembra) y [Cría] verde, [Adolescente]
  amarillo, [Adulto] gris.
- **Cuerpos visibles**: la presa abatida por un depredador cae con su animación de muerte y queda tendida en el suelo
  con su modelo real (tipo, edad, sexo, color, alfa); mientras el depredador come, el cuerpo se va consumiendo y
  desaparece al terminar dejando huesos y restos. Si nadie lo come se desvanece a los 5 minutos.
- El libro-guía explica todo lo nuevo (entrada "Reconocer a tus criaturas" y "Novedades 0.3.1").

## 0.3.0
Nuevo
- **Guía del Explorador**: libro-enciclopedia con portada, índice por secciones y 28 entradas (criaturas, vida y
  crianza, domesticación, comportamiento, objetos, consejos, novedades). Vista previa 3D real de cada criatura que cicla
  por etapas. Se entrega una vez al primer inicio de cada jugador. Contenido en JSON: las futuras versiones solo añaden archivos.
- **Dilophosaurus**: dos crestas, gorguera que se despliega con animación, veneno que ralentiza y ciega (con recarga y
  partículas), 3 etapas, huevo, nido de barro, domesticación por confianza y tiempo, glándula de veneno.
- **Etapa de adolescente** con modelo y proporciones propias en las 4 especies; estadísticas que crecen de forma continua
  con la edad; estirón con efectos al cambiar de etapa.
- **Rediseño**: terópodos con cuello en S, cola de 3 segmentos, cejas, brazos con manos, plumas (raptor), texturas con
  escamas, bandas y dientes; verificados con vistas previas.
- **Alfas**: nombre "Alfa" dorado, piezas propias (púas, cuernos / cresta de plumas), brillo en la oscuridad, armadura y
  resistencia al empuje, voz propia, Esencia alfa.
- **Nidos**: 3 tipos con modelo y textura propios (paja, barro, montículo); cada especie prefiere uno.
- **Huevos**: 4 aspectos de especie, hundidos en el nido, 3 fases de grietas, efectos de incubación (motas, copos, humo, crujidos).
- **Cuidado parental**: crías que siguen a su madre, la defienden, la madre vigila el nido y ataca si se lo roban; nidos
  salvajes con huevo (~30% de las hembras nuevas).
- **Sonidos nuevos** (82): síntesis por formantes con rugosidad y reverberación; voz distinta por especie, etapa y alfa;
  pasos propios, escupitajo y cascabeleo de gorguera.

Cambios
- Los huevos de v0.2.0 siguen siendo válidos. Formato de guardado compatible.
- Textura del dodo ampliada (64x96) para su adolescente y cresta de alfa.
