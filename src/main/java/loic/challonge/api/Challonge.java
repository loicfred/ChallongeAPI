package loic.challonge.api;

public class Challonge {
    protected String username;
    protected String apikey;

    public Challonge(String username, String apikey) {
        this.username = username;
        this.apikey = apikey;
    }

    public String getUsername() {
        return username;
    }
    public String getApikey() {
        return apikey;
    }
}
