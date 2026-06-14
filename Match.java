package dao;

public class Match {

    private int matchId;
    private String team1;
    private String team2;
    private String matchDate;
    private String venue;
    private String winner;

    // Default Constructor
    public Match() {
    }

    // Parameterized Constructor
    public Match(int matchId, String team1, String team2,
                 String matchDate, String venue, String winner) {
        this.matchId = matchId;
        this.team1 = team1;
        this.team2 = team2;
        this.matchDate = matchDate;
        this.venue = venue;
        this.winner = winner;
    }

    // Getters and Setters
    public int getMatchId() {
        return matchId;
    }

    public void setMatchId(int matchId) {
        this.matchId = matchId;
    }

    public String getTeam1() {
        return team1;
    }

    public void setTeam1(String team1) {
        this.team1 = team1;
    }

    public String getTeam2() {
        return team2;
    }

    public void setTeam2(String team2) {
        this.team2 = team2;
    }

    public String getMatchDate() {
        return matchDate;
    }

    public void setMatchDate(String matchDate) {
        this.matchDate = matchDate;
    }

    public String getVenue() {
        return venue;
    }

    public void setVenue(String venue) {
        this.venue = venue;
    }

    public String getWinner() {
        return winner;
    }

    public void setWinner(String winner) {
        this.winner = winner;
    }

    @Override
    public String toString() {
        return "Match [matchId=" + matchId +
               ", team1=" + team1 +
               ", team2=" + team2 +
               ", matchDate=" + matchDate +
               ", venue=" + venue +
               ", winner=" + winner + "]";
    }
}