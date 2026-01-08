class Solution {
    public String tictactoe(int[][] moves) {
        int[] rows = new int[3], cols = new int[3];
        int d1 = 0, d2 = 0;
        for (int i = 0; i < moves.length; i++) {
            int r = moves[i][0], c = moves[i][1];
            int v = i % 2 == 0 ? 1 : -1;
            rows[r] += v;
            cols[c] += v;
            if (r == c) d1 += v;
            if (r + c == 2) d2 += v;
            if (Math.abs(rows[r]) == 3 || Math.abs(cols[c]) == 3 || Math.abs(d1) == 3 || Math.abs(d2) == 3)
                return v == 1 ? "A" : "B";
        }
        return moves.length == 9 ? "Draw" : "Pending";
    }
}

