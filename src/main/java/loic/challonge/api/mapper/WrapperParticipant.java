package loic.challonge.api.mapper;

import loic.challonge.api.v1.model.Participant;

public class WrapperParticipant extends ChallongeAccountLink {
    public Participant participant;

    public Participant getParticipant() {
        participant.challonge = this.challonge;
        return participant;
    }
}
