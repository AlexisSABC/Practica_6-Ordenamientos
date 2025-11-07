package logicPack;

public class QuickSort {
    private int[] data;

    //Inicializar ordenamiento
    public QuickSort(int[] data){
        this.data = data;
        sort(data, 0, data.length - 1);

        for(Integer item: data){
            System.out.print(item + ", ");
        }
    }

    //Algoritmo QuickSort
    public void sort(int[] a, int ini, int fin){
        int izq = ini;
        int der = fin;
        int pos = ini;
        boolean ban = true;

        while(ban){
            ban = false;

            while((a[pos] <= a[der]) && (pos != der)){
                der = der - 1;
            }

            if(pos != der){
                int aux = a[pos];
                a[pos] = a[der];
                a[der] = aux;
                pos = der;

                while((a[pos] >= a[izq]) && (pos != izq)){
                    izq = izq + 1;
                }

                if(pos != izq){
                    ban = true;
                    aux = a[pos];
                    a[pos] = a[izq];
                    a[izq] = aux;
                    pos = izq;
                }
            }
        }

        if(pos - 1 > ini){
            sort(a, ini, pos - 1);
        }
        if(fin > pos + 1){
            sort(a, pos + 1, fin);
        }
    }
}