class Solution {
    public boolean isValidSudoku(char[][] board) {
        boolean result = true;
         Set<Character>[] rows = new HashSet[9];
        Set<Character>[] cols = new HashSet[9];
        Set<Character>[] squares = new HashSet[9];

        for (int i = 0; i < 9; i++) {
            rows[i] = new HashSet<>();
            cols[i] = new HashSet<>();
            squares[i] = new HashSet<>();
        }

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {

                char current = board[i][j];
                if (current == '.') {
                    continue;
                }
                if (!rows[i].add(current)) {
                    return false;
                }

                if (!cols[j].add(current)) {
                    return false;
                }

                // Check 3x3 square
                int squareIndex = (i / 3) * 3 + (j / 3);

                if (!squares[squareIndex].add(current)) {
                    return false;
                }
            }
        }

        return result;
    }
}
