public class GameLogic {
    private char[] board;

    public GameLogic() {
        board = new char[9];
        resetBoard();
    }

    // Menghapus isi papan menjadi kosong kembali
    public void resetBoard() {
        for (int i = 0; i < board.length; i++) {
            board[i] = ' ';
        }
    }

    // Validasi langkah, pastikan indeks benar dan sel masih kosong
    public boolean makeMove(int index, char symbol) {
        if (index < 0 || index >= 9) {
            return false;
        }
        if (board[index] != ' ') {
            return false;
        }
        board[index] = symbol;
        return true;
    }

    // Mengecek apakah simbol tertentu (X atau O) memenangkan permainan
    public boolean checkWinner(char symbol) {
        // Pola kemenangan: 3 horizontal, 3 vertikal, 2 diagonal
        int[][] patterns = {
            {0, 1, 2}, {3, 4, 5}, {6, 7, 8}, // Horizontal
            {0, 3, 6}, {1, 4, 7}, {2, 5, 8}, // Vertikal
            {0, 4, 8}, {2, 4, 6}             // Diagonal
        };

        for (int i = 0; i < patterns.length; i++) {
            int a = patterns[i][0];
            int b = patterns[i][1];
            int c = patterns[i][2];
            if (board[a] == symbol && board[b] == symbol && board[c] == symbol) {
                return true;
            }
        }
        return false;
    }

    // Mengecek apakah papan sudah penuh tanpa ada pemenang
    public boolean isDraw() {
        for (int i = 0; i < board.length; i++) {
            if (board[i] == ' ') {
                return false;
            }
        }
        return true;
    }

    // [TODO RESULT] Memilih sel kosong secara acak untuk langkah komputer ('O')
    public int computerMove() {
        java.util.Random rand = new java.util.Random();
        int index;
        
        // Terus mencari secara acak sampai menemukan sel yang masih kosong (' ')
        do {
            index = rand.nextInt(9);
        } while (board[index] != ' ' && !isDraw());
        
        return index;
    }

    public char[] getBoard() {
        return board;
    }
}