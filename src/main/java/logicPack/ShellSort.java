package logicPack;

public class ShellSort {
    private int[] data;

    //Inicializar ordenamiento
    public ShellSort(int[] data){
        this.data = data;
        shell(data, data.length);
    }

    //Algoritmo de Shell
    public void shell(int[] a, int n){
        int inter = n + 1;

        while (inter > 1) {
            inter = inter / 2;
            boolean band = true;

            while (band) {
                band = false;
                int i = 0;

                while ((i + inter) < n) {
                    if (a[i] > a[i + inter]) {
                        int aux = a[i];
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
