package logicPack;

public class RadixSortFloats {
    private double[] data;
    private long precisionFactor = 10000000000000000L; // 10^16 para 16 decimales

    public RadixSortFloats(double[] data) {
        this.data = data;
        radixDouble(data);
    }

    private void radixDouble(double[] a) {
        long[] posLong = toLongArray(a);

        // Encontrar el mínimo (por si hay negativos)
        long min = getMin(posLong);
        if (min < 0) {
            for (int i = 0; i < posLong.length; i++) {
                posLong[i] -= min; // desplazar todos para que sean >= 0
            }
        }

        radix(posLong);

        // Desplazar de vuelta al final
        if (min < 0) {
            for (int i = 0; i < posLong.length; i++) {
                posLong[i] += min;
            }
        }

        for (int i = 0; i < a.length; i++) {
            a[i] = posLong[i] / (double) precisionFactor;
        }
    }

    // Convertir double a long usando precisionFactor
    private long[] toLongArray(double[] a) {
        long[] result = new long[a.length];
        for (int i = 0; i < a.length; i++) {
            result[i] = Math.round(a[i] * precisionFactor);
        }
        return result;
    }

    // RadixSort para long
    private void radix(long[] a) {
        long max = getMax(a);
        long exp = 1;
        while (max / exp > 0) {
            counting(a, exp);
            exp *= 10;
        }
    }

    // Counting Sort para long según dígito
    private void counting(long[] a, long exp) {
        int n = a.length;
        long[] output = new long[n];
        int[] count = new int[10];

        for (int i = 0; i < n; i++) {
            count[(int) ((a[i] / exp) % 10)]++;
        }

        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }

        for (int i = n - 1; i >= 0; i--) {
            int index = (int) ((a[i] / exp) % 10);
            output[count[index] - 1] = a[i];
            count[index]--;
        }

        System.arraycopy(output, 0, a, 0, n);
    }

    private long getMax(long[] a) {
        long max = a[0];
        for (long num : a) if (num > max) max = num;
        return max;
    }

    private long getMin(long[] a) {
        long min = a[0];
        for (long num : a) if (num < min) min = num;
        return min;
    }
}