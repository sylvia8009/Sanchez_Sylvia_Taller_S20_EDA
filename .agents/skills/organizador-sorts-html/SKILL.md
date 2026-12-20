---
name: organizador-sorts-html
description: Genera un organizador grafico educativo en HTML5 autocontenido (organizador_sorts.html) comparando Bubble Sort optimizado, Insertion Sort y Selection Sort a partir del codigo fuente Java en src/.
---

# Instrucciones para generar `organizador_sorts.html`

Cuando el usuario solicite generar el organizador de algoritmos de ordenamiento, analiza todos los archivos `.java` dentro de `src/` y crea en la raíz del proyecto el archivo `organizador_sorts.html` como una página HTML5 limpia, moderna y autocontenida (con CSS interno en `<style>`, sin dependencias externas ni internet).

## Requisitos de contenido obligatorios

1. **Encabezado institucional y resumen:**
   - Título claro: *Organizador Gráfico: Algoritmos de Ordenamiento (Bubble Sort Optimizado, Insertion Sort y Selection Sort)*.
   - Breve introducción sobre el propósito del análisis empírico y teórico en Estructura de Datos.

2. **Mapa conceptual y cuadro comparativo de los 3 algoritmos:**
   - Comparar **Bubble Sort optimizado**, **Insertion Sort** y **Selection Sort** incluyendo:
     - Idea principal / mecanismo de funcionamiento.
     - Complejidad temporal: Mejor caso, Caso promedio y Peor caso (en notación Big-O).
     - Complejidad espacial.
     - Estabilidad (indicar cuáles son estables y por qué *Selection Sort* es inestable en su implementación clásica).
     - Tipo de movimiento predominante (intercambios adyacentes, desplazamientos o selección de mínimo).

3. **Diagrama visual de pasadas de Selection Sort (acotación a n - 1 intercambios):**
   - Mostrar paso a paso (pasadas `i = 0` hasta `i = n - 2`) la traza visual sobre el arreglo de prueba `{8, 3, 5, 1, 9, 2}` presente en `Main.java`.
   - Resaltar en cada pasada la sublista ordenada, el mínimo encontrado (`indiceMin`) y si hubo o no intercambio (`indiceMin != i`).
   - Explicar claramente por qué *Selection Sort* realiza **como máximo `n - 1` intercambios** (un único intercambio al cierre de cada pasada externa) frente a las n(n-1)/2 comparaciones fijas.

4. **Explicación guiada del código fuente en `src/`:**
   - Documentar la arquitectura del proyecto en `src/`:
     - Algoritmos principales: `BubbleSortOptimizado.java`, `InsertionSort.java` y `SelectionSort.java`.
     - Clases de soporte y métricas: `MetricasOrdenamiento.java` y `ComparadorEscenarios.java`.
     - Casos de aplicación con objetos: `RegistroNota.java` + `VerificadorEstabilidad.java` (estabilidad) y `ProductoTienda.java` + `OrdenadorObjetosSelection.java` (ordenamiento por precio).
     - Orquestador: `Main.java` y los resultados de los escenarios *Aleatorio* `{8, 3, 5, 1, 9, 2}` e *Invertido* `{6, 5, 4, 3, 2, 1}`.

## Criterios de diseño visual
- Usar tarjetas, tablas estilizadas, insignias de complejidad (`O(n)`, `O(n²)`), bloques de código legibles y una paleta de colores sobria y académica.
- Verificar que el archivo final se guarde exactamente como `organizador_sorts.html` en la raíz del repositorio.
