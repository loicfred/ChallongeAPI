package loic.challonge.api.mapper;

import loic.challonge.api.v1.model.Attachment;

public class WrapperAttachment extends ChallongeAccountLink {
    public Attachment attachment;

    public Attachment getAttachment() {
        attachment.challonge = this.challonge;
        return attachment;
    }
}
