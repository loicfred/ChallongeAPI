package loic.challonge.api.mapper;

import loic.challonge.api.Challonge;

public class ChallongeAccountLink {

    protected transient Challonge challonge;
    protected void setChallonge(Challonge challonge) {
        this.challonge = challonge;
    }
}
