# Changelog

## 0.4.0

Correcciones y mejoras
- **Alianzas entre dinosaurios domesticados**: los dinosaurios domesticados ya no pueden seleccionarse entre sí como objetivos, no se hacen daño entre ellos y los objetivos de represalia pasan por la misma comprobación de aliados.
- **Domesticación del Dilophosaurus**: reemplaza la espera de 2,5 minutos por cuatro ofrecimientos de pescado (puede variar con el nivel y si es alfa), realizados agachado y separados por 10 segundos. Cada ofrecimiento correcto activa el sonido y la animación de despliegue de la gorguera.
- **Nombre identificativo**: añade el símbolo ♂/♀ y la etapa Cría/Juvenil/Adulto directamente al nombre de cada dinosaurio. No añade una pantalla o interfaz nueva.
- **Cadáveres visibles**: al morir una criatura cazada por un carnívoro del mod, se conserva una copia visual de la entidad original con su modelo, textura y equipamiento. La copia aparece al finalizar la animación de muerte para evitar cuerpos superpuestos. El depredador se alimenta junto al cuerpo; el cadáver se retira al terminar de comer o tras 60 segundos. Se preservan los objetos obtenidos de la presa.
- **Compatibilidad de datos**: los datos nuevos son opcionales y no alteran los campos anteriores de las criaturas ni los huevos.

Verificación
- El validador estático pasa: 54 archivos Java, 112 JSON, 62 texturas y 82 sonidos.
- La compilación Forge y la prueba dentro de Minecraft aún están pendientes; deben confirmarse con GitHub Actions y en el juego.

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
