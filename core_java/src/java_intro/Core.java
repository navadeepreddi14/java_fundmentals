package java_intro;

public class Core {

    public static void main(String[] args) {

        int[][] arr = {
            {1, 2, 3, 4, 5},
            {6, 7, 8, 9, 10},
            {11, 12, 13, 14, 15}
        };

        for (int j = 0; j < arr[0].length; j++) {

            int min = arr[0][j];

            for (int i = 0; i < arr.length; i++) {

                if (min > arr[i][j]) {
                    min = arr[i][j];
                }
            }

            System.out.println("Column " + j + " minimum = " + min);
        }
    }
}