public class SaddlePoint {
    public static void main(String[] args) {
        int[][] a = {
            {3, 7, 8},
            {9, 11, 13},
            {15, 16, 17}
        };

        boolean found = false;

        for (int i = 0; i < a.length; i++) {
            int minCol = 0;

            for (int j = 1; j < a[i].length; j++) {
                if (a[i][j] < a[i][minCol])
                    minCol = j;
            }

            int val = a[i][minCol];
            boolean max = true;

            for (int k = 0; k < a.length; k++) {
                if (a[k][minCol] > val) {
                    max = false;
                    break;
                }
            }

            if (max) {
                System.out.println("Saddle Point: " + val +
                    " at (Row " + (i + 1) +
                    ", Col " + (minCol + 1) + ")");
                found = true;
            }
        }

        if (!found)
            System.out.println("No Saddle Point Found");
    }
}
