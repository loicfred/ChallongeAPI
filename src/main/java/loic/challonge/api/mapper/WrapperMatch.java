package loic.challonge.api.mapper;

import loic.challonge.api.v1.model.Match;

public class WrapperMatch extends ChallongeAccountLink {
    public Match match;

    public Match getMatch() {
        match.challonge = this.challonge;
        return match;
    }
}
