package loic.challonge.api.v1.model;

import loic.challonge.api.mapper.Service;
import loic.challonge.api.exception.DataAccessException;
import loic.challonge.api.mapper.ChallongeAccountLink;
import loic.challonge.api.mapper.WrapperMatch;
import loic.challonge.api.mapper.WrapperParticipant;
import loic.challonge.api.v1.model.enumeration.TournamentState;
import com.google.gson.reflect.TypeToken;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.lang.reflect.Type;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static loic.challonge.api.v1.Challonge.BASE_URL_V1;

public class Participant extends ChallongeAccountLink {

    public transient Tournament parentTournament;

    private Boolean active;
    private Long id;
    private String displayName;
    private Boolean checkInOpen;
    private Boolean hasIrrelevantSeed;
    private OffsetDateTime checked_in_at;
    private OffsetDateTime created_at;
    private Integer final_rank;
    private Long group_id;
    private String icon;
    private Long invitation_id;
    private String invite_email;
    private String name;
    private String misc;
    private Boolean on_waiting_list;
    private Integer seed;
    private Long tournament_id;
    private OffsetDateTime updated_at;
    private String challonge_username;
    private String challonge_email_address_verified;
    private Boolean removable;
    private Boolean participatable_or_invitation_attached;
    private Boolean confirm_remove;
    private Boolean invitation_pending;
    private String display_name_with_invitation_email_address;
    private String email_hash;
    private String username;
    private String attached_participatable_portrait_url;
    private Boolean can_check_in;
    private Boolean checked_in;
    private Boolean reactivatable;
    private List<Match> matches;

    public Long getId() {
        return id;
    }

    public Long getTournamentId() {
        return tournament_id;
    }

    public String getName() {
        return name;
    }

    public String getDisplayName() {
        return displayName;
    }

    public Boolean getCheckInOpen() {
        return checkInOpen;
    }

    public Boolean getHasIrrelevantSeed() {
        return hasIrrelevantSeed;
    }

    public String getChallongeUsername() {
        return challonge_username;
    }

    public Integer getSeed() {
        return seed;
    }

    public String getMisc() {
        return misc;
    }

    public Boolean getActive() {
        return active;
    }

    public OffsetDateTime getCheckedInAt() {
        return checked_in_at;
    }

    public OffsetDateTime getCreatedAt() {
        return created_at;
    }

    public Integer getFinalRank() {
        return final_rank;
    }

    public Long getGroupId() {
        return group_id;
    }

    public String getIcon() {
        return icon;
    }

    public Long getInvitationId() {
        return invitation_id;
    }

    public String getInviteEmail() {
        return invite_email;
    }

    public Boolean getOnWaitingList() {
        return on_waiting_list;
    }

    public OffsetDateTime getUpdatedAt() {
        return updated_at;
    }

    public String getChallongeEmailAddressVerified() {
        return challonge_email_address_verified;
    }

    public Boolean getRemovable() {
        return removable;
    }

    public Boolean getParticipatableOrInvitationAttached() {
        return participatable_or_invitation_attached;
    }

    public Boolean getConfirmRemove() {
        return confirm_remove;
    }

    public Boolean getInvitationPending() {
        return invitation_pending;
    }

    public String getDisplayNameWithInvitationEmailAddress() {
        return display_name_with_invitation_email_address;
    }

    public String getEmailHash() {
        return email_hash;
    }

    public String getUsername() {
        return username;
    }

    public String getAttachedParticipatablePortraitUrl() {
        return attached_participatable_portrait_url;
    }

    public Boolean getCanCheckIn() {
        return can_check_in;
    }

    public Boolean getCheckedIn() {
        return checked_in;
    }

    public Boolean getReactivatable() {
        return reactivatable;
    }

    public List<Match> getMatches() {
        if (matches == null) return new ArrayList<>();
        for (Match a : matches) {a.parentTournament = getParentTournament();}
        return matches;
    }
    public List<Match> getMatches(boolean refresh) throws DataAccessException {
        if (refresh) {
            matches = Service.GET_LIST(WrapperMatch[].class, challonge, BASE_URL_V1 + "/tournaments/" + getId() + "/matches.json"
                    + "?api_key=" + challonge.getApikey()).stream().map(WrapperMatch::getMatch).collect(Collectors.toList());
        }
        return getMatches();
    }


    public Tournament getParentTournament() {
        return parentTournament;
    }

    public Participant checkInParticipant() throws DataAccessException {
        return Service.PUT(WrapperParticipant.class, challonge, BASE_URL_V1 + "/tournaments/" + getTournamentId() + "/participants/" + getId() + "/check_in.json"
                + "?api_key=" + challonge.getApikey(), null).getParticipant();
    }
    public Participant UndoCheckInParticipant() throws DataAccessException {
        return Service.PUT(WrapperParticipant.class, challonge, BASE_URL_V1 + "/tournaments/" + getTournamentId() + "/participants/" + getId() + "/un_check_in.json"
                + "?api_key=" + challonge.getApikey(), null).getParticipant();
    }
    public Participant updateParticipant(ParticipantManager manager) throws DataAccessException {
        return Service.PUT(WrapperParticipant.class, challonge, BASE_URL_V1 + "/tournaments/" + getTournamentId() + "/participants/" + getId() + ".json"
                + "?api_key=" + challonge.getApikey(), manager).getParticipant();
    }
    public boolean deleteParticipant() throws DataAccessException {
        return Service.DELETE(WrapperParticipant.class, challonge, BASE_URL_V1 + "/tournaments/" + getTournamentId() + "/participants/" + getId() + ".json"
                + "?api_key=" + challonge.getApikey(), null).getParticipant() != null;
    }

    public boolean canModifySeed() {
        return getParentTournament().getState().equals(TournamentState.PENDING);
    }

    public ParticipantManager getManager() {
        return new ParticipantManager(this);
    }

    public static class ParticipantManager {
        private final ParticipantChanges participant = new ParticipantChanges();

        public ParticipantManager(Participant participant) {
            this.participant.name = participant.getName();
        }
        public ParticipantManager(String name) {
            this.participant.name = name;
        }

        public ParticipantManager name(String name) {
            this.participant.name = name;
            return this;
        }

        public ParticipantManager challongeUsername(String challongeUsername) {
            this.participant.challonge_username = challongeUsername;
            return this;
        }

        public ParticipantManager seed(int seed) {
            this.participant.seed = seed;
            return this;
        }

        public ParticipantManager misc(String misc) {
            this.participant.misc = misc;
            return this;
        }

        public ParticipantManager email(String email) {
            this.participant.email = email;
            return this;
        }

        public ParticipantManager inviteNameOrEmail(String inviteNameOrEmail) {
            this.participant.inviteNameOrEmail = inviteNameOrEmail;
            return this;
        }


        public static class ParticipantChanges {
            private String name;
            private String email;
            private String challonge_username;
            private Integer seed;
            private String misc;
            private String inviteNameOrEmail;
        }
    }

}
