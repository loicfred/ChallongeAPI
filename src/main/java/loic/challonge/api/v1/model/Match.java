package loic.challonge.api.v1.model;

import loic.challonge.api.mapper.Service;
import loic.challonge.api.exception.DataAccessException;
import loic.challonge.api.mapper.ChallongeAccountLink;
import loic.challonge.api.mapper.WrapperAttachment;
import loic.challonge.api.mapper.WrapperMatch;
import loic.challonge.api.v1.model.enumeration.MatchState;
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
import java.util.List;
import java.util.stream.Collectors;

import static loic.challonge.api.v1.Challonge.BASE_URL_V1;

public class Match extends ChallongeAccountLink {

    public transient Tournament parentTournament;

    private transient int P1Score;
    private transient int P2Score;

    private Integer attachment_count;
    private OffsetDateTime created_at;
    private Long group_id;
    private Boolean has_attachment;
    private Long id;
    private String identifier;
    private String location;
    private Long loser_id;
    private Long player1_id;
    private Boolean player1_is_prereq_match_loser;
    private Long player1_prereq_match_id;
    private Integer player1_votes;
    private Long player2_id;
    private Boolean player2_is_prereq_match_loser;
    private Long player2_prereq_match_id;
    private Integer player2_votes;
    private Integer round;
    private OffsetDateTime scheduled_time;
    private OffsetDateTime started_at;
    private MatchState state;
    private Long tournament_id;
    private OffsetDateTime underway_at;
    private OffsetDateTime updated_at;
    private Long winner_id;
    private String prerequisite_match_ids_csv;
    private String scores_csv;

    private OffsetDateTime completed_at;
    private Boolean optional;
    private Boolean forfeited;

    private List<Attachment> attachments;

    public Long getId() {
        return id;
    }

    public Long getTournamentId() {
        return tournament_id;
    }

    public Integer getAttachmentCount() {
        return attachment_count;
    }

    public OffsetDateTime getCreatedAt() {
        return created_at;
    }

    public Long getGroupId() {
        return group_id;
    }

    public Boolean getHasAttachment() {
        return has_attachment;
    }

    public String getIdentifier() {
        return identifier;
    }

    public String getLocation() {
        return location;
    }

    public Long getLoserId() {
        return loser_id;
    }

    public Long getWinnerId() {
        return winner_id;
    }

    public Long getPlayer1Id() {
        return player1_id;
    }

    public Boolean getPlayer1IsPrerequisiteMatchLoser() {
        return player1_is_prereq_match_loser;
    }

    public Long getPlayer1PrerequisiteMatchId() {
        return player1_prereq_match_id;
    }

    public Integer getPlayer1Votes() {
        return player1_votes;
    }

    public Long getPlayer2Id() {
        return player2_id;
    }

    public Boolean getPlayer2IsPrerequisiteMatchLoser() {
        return player2_is_prereq_match_loser;
    }

    public Long getPlayer2PrerequisiteMatchId() {
        return player2_prereq_match_id;
    }

    public Integer getPlayer2Votes() {
        return player2_votes;
    }

    public Integer getRound() {
        return round;
    }

    public OffsetDateTime getScheduledTime() {
        return scheduled_time;
    }

    public OffsetDateTime getStartedAt() {
        return started_at;
    }

    public MatchState getState() {
        return state;
    }

    public OffsetDateTime getUnderwayAt() {
        return underway_at;
    }

    public OffsetDateTime getUpdatedAt() {
        return updated_at;
    }

    public OffsetDateTime getCompletedAt() {
        return completed_at;
    }

    public String getPrerequisiteMatchIdsCsv() {
        return prerequisite_match_ids_csv;
    }

    public String getScoresCsv() {
        return scores_csv;
    }

    public Boolean getOptional() {
        return optional;
    }

    public Boolean getForfeited() {
        return forfeited;
    }

    public List<Attachment> getAttachments() {
        if (attachments == null) return new ArrayList<>();
        for (Attachment a : attachments) {a.parentMatch = this;}
        return attachments;
    }
    public List<Attachment> getAttachments(boolean refresh) throws DataAccessException {
        if (refresh) {
            attachments = Service.GET_LIST(WrapperAttachment[].class, challonge, BASE_URL_V1 + "/tournaments/" + getId() + "/matches/" + getId() + "/attachments.json"
                    + "?api_key=" + challonge.getApikey()).stream().map(WrapperAttachment::getAttachment).collect(Collectors.toList());
        }
        return getAttachments();
    }


    public Tournament getParentTournament() {
        return parentTournament;
    }


    public Match reopenMatch() throws DataAccessException {
        return Service.POST(WrapperMatch.class, challonge, BASE_URL_V1 + "/tournaments/" + getTournamentId() + "/matches/" + getId() + "/reopen.json"
                + "?api_key=" + challonge.getApikey(), null).getMatch();
    }
    public Match markAsUnderwayMatch() throws DataAccessException {
       return Service.POST(WrapperMatch.class, challonge, BASE_URL_V1 + "/tournaments/" + getTournamentId() + "/matches/" + getId() + "/mark_as_underway.json"
                + "?api_key=" + challonge.getApikey(), null).getMatch();
    }
    public Match unmarkAsUnderwayMatch() throws DataAccessException {
       return Service.POST(WrapperMatch.class, challonge, BASE_URL_V1 + "/tournaments/" + getTournamentId() + "/matches/" + getId() + "/unmark_as_underway.json"
                + "?api_key=" + challonge.getApikey(), null).getMatch();
    }
    public Match updateMatch(MatchManager manager) throws DataAccessException {
        return Service.PUT(WrapperMatch.class, challonge, BASE_URL_V1 + "/tournaments/" + getTournamentId() + "/matches/" + getId() + ".json"
                + "?api_key=" + challonge.getApikey(), manager).getMatch();
    }

    public Attachment createAttachment(Attachment.AttachmentManager manager) throws DataAccessException {
        return Service.POST(WrapperAttachment.class, challonge, BASE_URL_V1 + "/tournaments/" + getTournamentId() + "/matches/" + getId() + "/attachments.json"
                + "?api_key=" + challonge.getApikey(), manager).getAttachment();
    }

    public boolean isFinished() {
        return MatchState.COMPLETE.equals(getState());
    }
    public boolean isOpen() {
        return MatchState.OPEN.equals(getState());
    }
    public boolean isPending() {
        return MatchState.PENDING.equals(getState());
    }
    public boolean isScoreTied() {
        assignScore();
        return P1Score == P2Score;
    }

    public boolean canAddScore() {
        return isOpen();
    }
    public boolean canVote() {
        return isPending() || isOpen();
    }
    public boolean canReopen() {
        return getParentTournament().getState().equals(TournamentState.GROUP_STAGES_UNDERWAY)
                || getParentTournament().getState().equals(TournamentState.UNDERWAY);
    }

    public Participant getParticipant1() throws DataAccessException {
        return getParentTournament().getParticipantById(getPlayer1Id());
    }
    public Participant getParticipant2() throws DataAccessException {
        return getParentTournament().getParticipantById(getPlayer2Id());
    }
    public int getP1Score() {
        assignScore();
        return P1Score;
    }
    public int getP2Score() {
        assignScore();
        return P2Score;
    }
    public Participant getWinner() throws DataAccessException {
        if (getWinnerId() == null) return null;
        return getParentTournament().getParticipantById(getWinnerId());
    }
    public Participant getLoser() throws DataAccessException {
        if (getLoserId() == null) return null;
        return getParentTournament().getParticipantById(getLoserId());
    }
    public Match getPlayer1PrerequisiteMatch(boolean includeAttachments) throws DataAccessException {
        return getParentTournament().getMatchById(getPlayer1PrerequisiteMatchId(), includeAttachments);
    }
    public Match getPlayer2PrerequisiteMatch(boolean includeAttachments) throws DataAccessException {
        return getParentTournament().getMatchById(getPlayer2PrerequisiteMatchId(), includeAttachments);
    }


    public MatchManager getManager() {return new MatchManager(this);}

    public static class MatchManager {
        private final MatchChanges match = new MatchChanges();

        public MatchManager(Match match) {}

        public MatchManager winnerId(Long winnerId) {
            this.match.winnerId = winnerId;
            return this;
        }
        public MatchManager votesForPlayer1(Integer votesForPlayer1) {
            this.match.votesForPlayer1 = votesForPlayer1;
            return this;
        }
        public MatchManager votesForPlayer2(Integer votesForPlayer2) {
            this.match.votesForPlayer2 = votesForPlayer2;
            return this;
        }
        public MatchManager scoresCsv(int participant1score, int participant2score) {
            this.match.scoresCsv = participant1score + "-" + participant2score;
            return this;
        }


        public static class MatchChanges {
            private Long winnerId;
            private Integer votesForPlayer1;
            private Integer votesForPlayer2;
            private String scoresCsv;
        }
    }

    private void assignScore() {
        String score = getScoresCsv();
        if (score.length() > 0) {
            if (score.contains("--")) {
                score = score.replaceAll("--", " - -");
            } else {
                if (score.charAt(0) == '-') {
                    score = score.replaceFirst("-", "_").replaceAll("-", " - ");
                    score = score.replaceFirst("_", "-");
                } else {
                    score = score.replaceAll("-", " - ");
                }
            }
            this.P1Score = Integer.parseInt(score.split(" - ")[0]);
            this.P2Score = Integer.parseInt(score.split(" - ")[1]);
        }
    }
}
