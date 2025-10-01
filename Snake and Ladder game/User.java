public class User {
    String username, fullname;
    int rank, currLocation;

    public User(String username, String fullname) {
        this.username = username;
        this.fullname = fullname;
        this.rank = 0;
        currLocation = 0;
    }

    public void setRank(int rank) {
        this.rank = rank;
    }
}
