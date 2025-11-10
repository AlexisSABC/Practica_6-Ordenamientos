package logicPack;

public class ShellSort {
    private double[] data;

    // Inicializar ordenamiento
    public ShellSort(double[] data){
        this.data = data;
        shell(data, data.length);

        // Imprimir resultados
        for(double item: data){
            System.out.print(item + ", ");
        }
    }

    // Algoritmo de Shell
    public void shell(double[] a, int n){
        int inter = n + 1;

        while (inter > 1) {
            inter = inter / 2;
            boolean band = true;

            while (band) {
                band = false;
                int i = 0;

                while ((i + inter) < n) {
                    if (a[i] > a[i + inter]) {
                        double aux = a[i];
                        a[i] = a[i + inter];
                        a[i + inter] = aux;
                        band = true;
                    }
                    i = i + 1;
                }
            }
        }
    }
}