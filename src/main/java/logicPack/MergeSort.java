package logicPack;

public class MergeSort {
    private double[] data;

    // Inicializar ordenamiento
    public MergeSort(double[] data){
        this.data = data;
        sort(data, 0, data.length - 1);

        for(double item: data){
            System.out.print(item + ", ");
        }
    }

    // Primera parte de Merge Sort
    public void sort(double[] a, int l, int r){
        if (l < r) {
            int m = l + (r - l) / 2;
            sort(a, l, m);
            sort(a, m + 1, r);
            merge(a, l, m, r);
        }
    }

    // Algoritmo MergeSort
    public void merge(double[] a, int l, int m, int r){
        int n1 = m - l + 1;
        int n2 = r - m;

        double L[] = new double[n1];
        double R[] = new double[n2];

        for (int i = 0; i < n1; ++i){
            L[i] = a[l + i];
        }

        for (int j = 0; j < n2; ++j) {
            R[j] = a[m + 1 + j];
        }

        int i = 0;
        int j = 0;
        int k = l;

        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                a[k] = L[i];
                i++;
            } else {
                a[k] = R[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            a[k] = L[i];
            i++;
            k++;
        }

        while (j < n2) {
            a[k] = R[j];
            j++;
            k++;
        }
    }
}