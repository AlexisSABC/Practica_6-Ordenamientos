package logicPack;

public class RadixSortIntegers {
    private int[] data;

    //Inicializar ordenamiento
    public RadixSortIntegers(int[] data){
        this.data = data;
        radix(data);

        for(Integer item: data){
            System.out.print(item + ", ");
        }
    }

    //Algoritmo Radix Sort
    public void radix(int[] a){
        if(a.length > 1){
            int max = getMax(a);
            int exp = 1;

            while((max / exp) > 0){
                counting(a, exp);
                exp *= 10;
            }
        }
    }

    //Algoritmo Counting Sort
    public void counting(int[] a, int exp){
        int n = a.length;
        int[] out = new int[n];
        int[] count = new int[10];

        // Veces de aparicion del digito
        for(int i = 0; i < n; i++){
            int digit = (a[i] / exp) % 10;
            count[digit]++;
        }

        // Pocisiones iniciales (Sumatoria de ocurrencias)
        for(int i = 1; i < 10; i++){
            count[i] += count[i - 1];
        }

        //Construir arreglo ordenado
        for(int i = n - 1; i >= 0; i--){
            int digit = (a[i] / exp) % 10;
            int position = count[digit] - 1;
            out[position] = a[i];
            count[digit]--;
        }

        //Copiar a areglo original
        for(int i = 0; i < n; i++){
            a[i] = out[i];
        }
    }

    //Obtener numero maximo
    private int getMax(int[] a) {
        int m = a[0];

        for(int i = 0; i < a.length; i++){
            if(a[i] > m){
                m = a[i];
            }
        }

        return m;
    }
}