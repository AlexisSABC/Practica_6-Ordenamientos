package logicPack;

public class SelectionSort {
    private int[] data;

    //Inicializar ordenamiento
    public SelectionSort(int[] data){
        this.data = data;
        seleccion(data, data.length);

        for(Integer item: data){
            System.out.print(item + ", ");
        }
    }

    //Algoritmo de seleccion directa
    public void seleccion(int[] a, int n) {
        for (int i = 0; i < n - 1; i++) {
            int menor = a[i];
            int k = i;

            // Buscar el menor en el resto del arreglo
            for (int j = i + 1; j < n; j++) {
                if (a[j] < menor) {
                    menor = a[j];
                    k = j;
                }
            }

            // Intercambiar a[i] con a[k]
            a[k] = a[i];
            a[i] = menor;
        }
    }
}