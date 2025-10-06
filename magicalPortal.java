public class magicalPortal {

    static String activatePortal(int[][] matrix, int target) {
        int n = matrix.length;
        int m = matrix[0].length;
        int row = 0, col = m - 1;

        while (row < n && col >= 0) {
            if (matrix[row][col] == target) return "Activated";
            else if (matrix[row][col] > target) col--;
            else row++;
        }
        return "Failed";
    }

    public static void main(String[] args) {
        int[][] matrix = {
            {1, 2, 8},
            {3, 6, 10},
            {7, 9, 12}
        };
        int target = 9;
        System.out.println(activatePortal(matrix, target));
    }
}

