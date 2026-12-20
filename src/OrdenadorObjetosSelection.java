import java.util.Arrays;

public class OrdenadorObjetosSelection {

    // TODO 2: Ordenar una copia del arreglo de ProductoTienda por su atributo precio (menor a mayor)
    // aplicando el algoritmo Selection Sort:
    // - Usar getPrecio() en la comparacion datos[j].getPrecio() < datos[indiceMin].getPrecio().
    // - Intercambiar solo cuando indiceMin != i al cierre de la pasada.
    // - Retornar el nuevo arreglo ordenado.
    public ProductoTienda[] ordenarPorPrecio(ProductoTienda[] original) {
        ProductoTienda[] datos = Arrays.copyOf(original, original.length);
        int n = datos.length;

        for (int i = 0; i < n - 1; i++) {
            int indiceMin = i;
            for (int j = i + 1; j < n; j++) {
                if (datos[j].getPrecio() < datos[indiceMin].getPrecio()) {
                    indiceMin = j;
                }
            }
            if (indiceMin != i) {
                ProductoTienda temp = datos[i];
                datos[i] = datos[indiceMin];
                datos[indiceMin] = temp;
            }
        }
        return datos;
    }
}
