public class Player {
    private int id;
    private String username;
    private int wins;
    private int losses;
    private int draws;
    private int score;

    // Lengkapi constructor untuk menginisialisasi atribut pemain
    public Player(int id, String username, int wins, int losses, int draws, int score) {
        this.id = id;
        this.username = username;
        this.wins = wins;
        this.losses = losses;
        this.draws = draws;
        this.score = score;
    }

    // Lengkapi getter methods untuk setiap atribut
    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public int getWins() {
        return wins;
    }

    public int getLosses() {
        return losses;
    }

    public int getDraws() {
        return draws;
    }

    public int getScore() {
        return score;
    }
}