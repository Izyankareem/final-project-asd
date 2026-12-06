import java.util.Arrays;

public class Sort {
    public static void mergeSort(int[] input) {
        if (input.length <= 1)
            return;

        int mid = input.length / 2;
        int[] left = Arrays.copyOfRange(input, 0, mid);
        int[] right = Arrays.copyOfRange(input, mid, input.length);

        mergeSort(left);
        mergeSort(right);
        merge(left, right, input);
    }

    private static void merge(int[] left, int[] right, int[] input) {
        int i = 0, j = 0, k = 0;
        while (i < left.length && j < right.length) {
            if (left[i] <= right[j])
                input[k++] = left[i++];
            else
                input[k++] = right[j++];
        }

        while (i < left.length)
            input[k++] = left[i++];
        while (j < right.length)
            input[k++] = right[j++];
    }
}
