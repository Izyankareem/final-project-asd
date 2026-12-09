import java.util.Arrays;

public class Sort {
    public static void mergeSortMenu(Menu[] input, boolean ascending) {
        if (input.length <= 1)
            return;

        int mid = input.length / 2;
        Menu[] left = Arrays.copyOfRange(input, 0, mid);
        Menu[] right = Arrays.copyOfRange(input, mid, input.length);

        mergeSortMenu(left, ascending);
        mergeSortMenu(right, ascending);
        mergeMenu(left, right, input, ascending);
    }

    private static void mergeMenu(Menu[] left, Menu[] right, Menu[] input, boolean ascending) {
        int i = 0, j = 0, k = 0;
        while (i < left.length && j < right.length) {
            boolean ambilKiri = ascending
                    ? left[i].sold <= right[j].sold
                    : left[i].sold >= right[j].sold;

            if (ambilKiri)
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
