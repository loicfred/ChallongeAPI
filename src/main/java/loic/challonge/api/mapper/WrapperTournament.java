package loic.challonge.api.mapper;

import loic.challonge.api.v1.model.Tournament;

public class WrapperTournament extends ChallongeAccountLink {
    public Tournament tournament = null;
    public WrapperTournament() {}

    public Tournament getTournament() {
        tournament.challonge = this.challonge;
        return tournament;
    }
}
