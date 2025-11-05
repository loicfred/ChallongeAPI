package loic.challonge.api.v1.model;

import loic.challonge.api.mapper.*;
import loic.challonge.api.exception.DataAccessException;
import com.google.gson.annotations.SerializedName;
import loic.challonge.api.v1.model.enumeration.*;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import static loic.challonge.api.v1.Challonge.BASE_URL_V1;

public class Tournament extends ChallongeAccountLink {

    private Boolean accept_attachments;
    private Boolean allow_participant_match_reporting;
    private Boolean anonymous_voting;
    private String category;
    private Long check_in_duration;
    private OffsetDateTime completed_at;
    private OffsetDateTime created_at;
    private Boolean created_by_api;
    private Boolean credit_capped;
    private String description;
    private Long game_id;
    private Boolean group_stages_enabled;
    private Boolean hide_forum;
    private Boolean hide_seeds;
    private Boolean hold_third_place_match;
    private Long id;
    private Integer max_predictions_per_user;
    private String name;
    private Boolean notify_users_when_matches_open;
    private Boolean notify_users_when_the_tournament_ends;
    private Boolean open_signup;
    private Integer participants_count;
    private Integer prediction_method;
    private OffsetDateTime predictions_opened_at;

    @SerializedName("private")
    private Boolean privateOnly;

    private Integer progress_meter;
    private Float pts_for_bye;
    private Float pts_for_game_tie;
    private Float pts_for_game_win;
    private Float pts_for_match_tie;
    private Float pts_for_match_win;
    private Boolean quick_advance;
    private RankedBy ranked_by;
    private Boolean require_score_agreement;
    private Float rr_pts_for_game_tie;
    private Float rr_pts_for_game_win;
    private Float rr_pts_for_match_tie;
    private Float rr_pts_for_match_win;
    private Boolean sequential_pairings;
    private Boolean show_rounds;
    private Integer signup_cap;
    private OffsetDateTime start_at;
    private OffsetDateTime started_at;
    private OffsetDateTime started_checking_in_at;
    private TournamentState state;
    private Integer swiss_rounds;
    private Boolean teams;
    private List<TieBreak> tieBreaks;
    private TournamentType tournament_type;
    private OffsetDateTime updated_at;
    private String url;
    private String description_source;
    private String subdomain;
    private String full_challonge_url;
    private String live_image_url;
    private String sign_up_url;
    private Boolean review_before_finalizing;
    private Boolean accepting_predictions;
    private Boolean participants_locked;
    private String game_name;
    private Boolean participants_swappable;
    private Boolean team_convertable;

    private Boolean ranked;
    private Boolean predictTheLosersBracket;
    private Integer roundRobinIterations;
    private Float registrationFee;
    private String registrationType;
    private Boolean group_stages_were_started;
    private OffsetDateTime lockedAt;
    private Long eventId;
    private Boolean publicPredictionsBeforeStartTime;
    private GrandFinalsModifier grandFinalsModifier;

    private List<Participant> participants;
    private List<Match> matches;

    public Long getId() {
        return id;
    }

    public String getUrl() {
        return url;
    }

    public String getName() {
        return name;
    }

    public TournamentType getTournamentType() {
        return tournament_type;
    }

    public String getSubdomain() {
        return subdomain;
    }

    public String getDescription() {
        return description;
    }

    public Boolean getOpenSignup() {
        return open_signup;
    }

    public Boolean getHoldThirdPlaceMatch() {
        return hold_third_place_match;
    }

    public Boolean getRanked() {
        return ranked;
    }

    public Boolean getPredictTheLosersBracket() {
        return predictTheLosersBracket;
    }

    public Float getPointsForMatchWin() {
        return pts_for_match_win;
    }

    public Float getPointsForMatchTie() {
        return pts_for_match_tie;
    }

    public Float getPointsForGameWin() {
        return pts_for_game_win;
    }

    public Float getPointsForGameTie() {
        return pts_for_game_tie;
    }

    public Float getPointsForBye() {
        return pts_for_bye;
    }

    public Integer getSwissRounds() {
        return swiss_rounds;
    }

    public RankedBy getRankedBy() {
        return ranked_by;
    }

    public Integer getRoundRobinIterations() {
        return roundRobinIterations;
    }

    public Float getRoundRobinPointsForGameWin() {
        return rr_pts_for_game_win;
    }

    public Float getRoundRobinPointsForGameTie() {
        return rr_pts_for_game_tie;
    }

    public Float getRoundRobinPointsForMatchWin() {
        return rr_pts_for_match_win;
    }

    public Float getRoundRobinPointsForMatchTie() {
        return rr_pts_for_match_tie;
    }

    public Boolean getAcceptAttachments() {
        return accept_attachments;
    }

    public Boolean getHideForum() {
        return hide_forum;
    }

    public Boolean getShowRounds() {
        return show_rounds;
    }

    public Boolean getPrivateOnly() {
        return privateOnly;
    }

    public Boolean getNotifyUsersWhenTheTournamentEnds() {
        return notify_users_when_the_tournament_ends;
    }

    public Boolean getSequentialPairings() {
        return sequential_pairings;
    }

    public Float getRegistrationFee() {
        return registrationFee;
    }

    public String getRegistrationType() {
        return registrationType;
    }

    public Integer getSignupCap() {
        return signup_cap;
    }

    public OffsetDateTime getStartAt() {
        return start_at;
    }

    public Long getCheckInDuration() {
        return check_in_duration;
    }

    public Boolean getAllowParticipantMatchReporting() {
        return allow_participant_match_reporting;
    }

    public Boolean getAnonymousVoting() {
        return anonymous_voting;
    }

    public String getCategory() {
        return category;
    }

    public OffsetDateTime getCompletedAt() {
        return completed_at;
    }

    public OffsetDateTime getCreatedAt() {
        return created_at;
    }

    public Boolean getCreatedByApi() {
        return created_by_api;
    }

    public Boolean getCreditCapped() {
        return credit_capped;
    }

    public Long getGameId() {
        return game_id;
    }

    public Boolean getGroupStagesEnabled() {
        return group_stages_enabled;
    }

    public Boolean getHideSeeds() {
        return hide_seeds;
    }

    public Integer getMaxPredictionsPerUser() {
        return max_predictions_per_user;
    }

    public Boolean getNotifyUsersWhenMatchesOpen() {
        return notify_users_when_matches_open;
    }

    public Integer getParticipantsCount() {
        return participants_count;
    }

    public Integer getPredictionMethod() {
        return prediction_method;
    }

    public OffsetDateTime getPredictionsOpenedAt() {
        return predictions_opened_at;
    }

    public Integer getProgressMeter() {
        return progress_meter;
    }

    public Boolean getQuickAdvance() {
        return quick_advance;
    }

    public Boolean getRequireScoreAgreement() {
        return require_score_agreement;
    }

    public OffsetDateTime getStartedAt() {
        return started_at;
    }

    public OffsetDateTime getStartedCheckingInAt() {
        return started_checking_in_at;
    }

    public TournamentState getState() {
        return state;
    }

    public Boolean getTeams() {
        return teams;
    }

    public List<TieBreak> getTieBreaks() {
        return tieBreaks;
    }

    public OffsetDateTime getUpdatedAt() {
        return updated_at;
    }

    public String getDescriptionSource() {
        return description_source;
    }

    public String getFullChallongeUrl() {
        return full_challonge_url;
    }

    public String getLiveImageUrl() {
        return live_image_url;
    }

    public String getSignUpUrl() {
        return sign_up_url;
    }

    public Boolean getReviewBeforeFinalizing() {
        return review_before_finalizing;
    }

    public Boolean getAcceptingPredictions() {
        return accepting_predictions;
    }

    public Boolean getParticipantsLocked() {
        return participants_locked;
    }

    public String getGameName() {
        return game_name;
    }

    public Boolean getParticipantsSwappable() {
        return participants_swappable;
    }

    public Boolean getTeamConvertable() {
        return team_convertable;
    }

    public Boolean getGroupStagesWereStarted() {
        return group_stages_were_started;
    }

    public OffsetDateTime getLockedAt() {
        return lockedAt;
    }

    public Long getEventId() {
        return eventId;
    }

    public Boolean getPublicPredictionsBeforeStartTime() {
        return publicPredictionsBeforeStartTime;
    }

    public GrandFinalsModifier getGrandFinalsModifier() {
        return grandFinalsModifier;
    }

    public List<Participant> getParticipants() {
        if (participants == null) return new ArrayList<>();
        for (Participant a : participants) a.parentTournament = this;
        return participants;
    }
    public List<Participant> getParticipants(boolean refresh) throws DataAccessException {
        if (refresh) {
            participants = Service.GET_LIST(WrapperParticipant[].class, challonge, BASE_URL_V1 + "/tournaments/" + getId() + "/participants.json" + "?api_key=" + challonge.getApikey()).stream()
                    .map(WrapperParticipant::getParticipant).collect(Collectors.toList());
        }
        return getParticipants();

   }
    public List<Match> getMatches() {
        if (matches == null) return new ArrayList<>();
        for (Match a : matches) a.parentTournament = this;
        return matches;
    }
    public List<Match> getMatches(boolean refresh) throws DataAccessException {
        if (refresh) {
            matches = Service.GET_LIST(WrapperMatch[].class, challonge, BASE_URL_V1 + "/tournaments/" + getId() + "/matches.json" + "?api_key=" + challonge.getApikey()).stream()
                    .map(WrapperMatch::getMatch).collect(Collectors.toList());
        }
        return getMatches();
    }

    public Tournament startTournament() throws DataAccessException {
        if (TournamentState.PENDING.equals(getState())) {
            return Service.POST(WrapperTournament.class, challonge, BASE_URL_V1 + "/tournaments/" + getId() + "/start.json"
                    + "?api_key=" + challonge.getApikey() + "&include_participants=" + 1 + "&include_matches=" + 1, null).getTournament();
        }
        return this;
    }
    public Tournament resetTournament() throws DataAccessException {
        return Service.POST(WrapperTournament.class, challonge, BASE_URL_V1 + "/tournaments/" + getId() + "/reset.json"
                + "?api_key=" + challonge.getApikey() + "&include_participants=" + 1 + "&include_matches=" + 1, null).getTournament();
    }
    public Tournament finalizeTournament() throws DataAccessException {
        return Service.POST(WrapperTournament.class, challonge, BASE_URL_V1 + "/tournaments/" + getId() + "/finalize.json"
                + "?api_key=" + challonge.getApikey() + "&include_participants=" + 1 + "&include_matches=" + 1, null).getTournament();
    }
    public Tournament processCheckInsTournament() throws DataAccessException {
        return Service.POST(WrapperTournament.class, challonge, BASE_URL_V1 + "/tournaments/" + getId() + "/process_check_ins.json"
                + "?api_key=" + challonge.getApikey() + "&include_participants=" + 1 + "&include_matches=" + 1, null).getTournament();
    }
    public Tournament abortCheckInTournament() throws DataAccessException {
        return Service.POST(WrapperTournament.class, challonge, BASE_URL_V1 + "/tournaments/" + getId() + "/abort_check_in.json"
                + "?api_key=" + challonge.getApikey() + "&include_participants=" + 1 + "&include_matches=" + 1, null).getTournament();
    }
    public Tournament openForPredictionsTournament() throws DataAccessException {
        return Service.POST(WrapperTournament.class, challonge, BASE_URL_V1 + "/tournaments/" + getId() + "/open_for_predictions.json"
                + "?api_key=" + challonge.getApikey() + "&include_participants=" + 1 + "&include_matches=" + 1, null).getTournament();
    }
    public Tournament updateTournament(TournamentManager manager) throws DataAccessException {
        return Service.PUT(WrapperTournament.class, challonge, BASE_URL_V1 + "/tournaments/" + getId() + ".json"
                + "?api_key=" + challonge.getApikey() + "&include_participants=" + 1 + "&include_matches=" + 1, null).getTournament();
    }
    public boolean deleteTournament() throws DataAccessException {
        return Service.DELETE(WrapperTournament.class, challonge, BASE_URL_V1 + "/tournaments/" + getId() + ".json"
                + "?api_key=" + challonge.getApikey() + "&include_participants=" + 1 + "&include_matches=" + 1, null).getTournament() != null;
    }


    public Participant createParticipant(Participant.ParticipantManager manager) throws DataAccessException {
        if (TournamentState.PENDING.equals(getState())) {
            return Service.POST(WrapperParticipant.class, challonge, BASE_URL_V1 + "/tournaments/" + getId() + "/participants.json"
                    + "?api_key=" + challonge.getApikey(), manager).getParticipant();
        }
        return null;
    }
    public List<Participant> bulkAddParticipant(Participant.ParticipantManager... manager) throws DataAccessException {
        if (TournamentState.PENDING.equals(getState())) {
            return Service.POST_LIST(WrapperParticipant[].class, challonge, BASE_URL_V1 + "/tournaments/" + getId() + "/participants.json"
                    + "?api_key=" + challonge.getApikey(), manager).stream().map(WrapperParticipant::getParticipant).collect(Collectors.toList());
        }
        return null;
    }
    public boolean randomizeParticipant() throws DataAccessException {
        if (TournamentState.PENDING.equals(getState())) {
            return Service.POST(WrapperParticipant.class, challonge, BASE_URL_V1 + "/tournaments/" + getId() + "/participants/randomize.json"
                    + "?api_key=" + challonge.getApikey(), null).getParticipant() != null;
        }
        return false;
    }
    public boolean clearParticipant() throws DataAccessException {
        if (TournamentState.PENDING.equals(getState())) {
            return Service.DELETE(WrapperParticipant.class, challonge, BASE_URL_V1 + "/tournaments/" + getId() + "/participants/clear.json"
                    + "?api_key=" + challonge.getApikey(), null).getParticipant() != null;
        }
        return false;
    }

    public Participant getParticipantById(String participantId) throws DataAccessException {
        return getParticipantById(participantId, false);
    }
    public Participant getParticipantById(Long participantId) throws DataAccessException {
        return getParticipantById(participantId, false);
    }
    public Participant getParticipantById(String participantId, boolean includeMatches) throws DataAccessException {
        return getParticipantById(Long.valueOf(participantId), includeMatches);
    }
    public Participant getParticipantById(Long participantId, boolean includeMatches) throws DataAccessException {
        return Service.GET(WrapperParticipant.class, challonge, BASE_URL_V1 + "/tournaments/" + getId() + "/participants/" + participantId + ".json"
                + "?api_key=" + challonge.getApikey() + "&include_matches=" + (includeMatches ? 1 : 0)).getParticipant();
    }


    public Match getMatchById(Long matchId) throws DataAccessException {
        return getMatchById(matchId, false);
    }
    public Match getMatchById(Long matchId, boolean includeAttachments) throws DataAccessException {
        return Service.GET(WrapperMatch.class, challonge, BASE_URL_V1 + "/tournaments/" + getId() + "/matches/" + matchId + ".json"
                + "?api_key=" + challonge.getApikey() + "&include_attachments=" + (includeAttachments ? 1 : 0)).getMatch();
    }

    public boolean canStart() throws DataAccessException {
        return TournamentState.PENDING.equals(getState()) && getParticipants(true).size() >= 2;
    }
    public boolean isSignUpCapValid(int signup_cap) {
        return signup_cap > 3;
    }
    public boolean canAddOrRemoveParticipant() throws DataAccessException {
        return TournamentState.PENDING.equals(getState()) && (getSignupCap() == null || getParticipants(true).size() < getSignupCap());
    }
    public boolean canFinalize() throws DataAccessException {
        return TournamentState.AWAITING_REVIEW.equals(getState()) && getMatches(true).stream().allMatch(Match::isFinished);
    }

    public TournamentManager getManager() {
        return new TournamentManager(this);
    }

    public static class TournamentManager {
        private final TournamentChanges tournament = new TournamentChanges();

        public TournamentManager(Tournament tournament) {
            this.tournament.name = tournament.getName();
        }
        public TournamentManager(String name) {
            this.tournament.name = name;
        }

        public TournamentManager name(String name) {
            this.tournament.name = name;
            return this;
        }
        public TournamentManager type(TournamentType type) {
            this.tournament.tournament_type = type;
            return this;
        }

        public TournamentManager url(String url) {
            this.tournament.url = url;
            return this;
        }

        public TournamentManager subdomain(String subdomain) {
            this.tournament.subdomain = subdomain;
            return this;
        }

        public TournamentManager description(String description) {
            this.tournament.description = description;
            return this;
        }

        public TournamentManager openSignup(Boolean openSignup) {
            this.tournament.open_signup = openSignup;
            return this;
        }

        public TournamentManager holdThirdPlaceMatch(Boolean holdThirdPlaceMatch) {
            this.tournament.hold_third_place_match = holdThirdPlaceMatch;
            return this;
        }

        public TournamentManager pointsForMatchWin(Float pointsForMatchWin) {
            this.tournament.pts_for_match_win = pointsForMatchWin;
            return this;
        }

        public TournamentManager pointsForMatchTie(Float pointsForMatchTie) {
            this.tournament.pts_for_match_tie = pointsForMatchTie;
            return this;
        }

        public TournamentManager pointsForGameWin(Float pointsForGameWin) {
            this.tournament.pts_for_game_win = pointsForGameWin;
            return this;
        }

        public TournamentManager pointsForGameTie(Float pointsForGameTie) {
            this.tournament.pts_for_game_tie = pointsForGameTie;
            return this;
        }

        public TournamentManager pointsForBye(Float pointsForBye) {
            this.tournament.pts_for_bye = pointsForBye;
            return this;
        }

        public TournamentManager swissRounds(Integer swissRounds) {
            this.tournament.swiss_rounds = swissRounds;
            return this;
        }

        public TournamentManager rankedBy(RankedBy rankedBy) {
            this.tournament.ranked_by = rankedBy;
            return this;
        }

        public TournamentManager roundRobinPointsForGameWin(Float roundRobinPointsForGameWin) {
            this.tournament.rr_pts_for_match_win = roundRobinPointsForGameWin;
            return this;
        }

        public TournamentManager roundRobinPointsForGameTie(Float roundRobinPointsForGameTie) {
            this.tournament.rr_pts_for_match_tie = roundRobinPointsForGameTie;
            return this;
        }

        public TournamentManager roundRobinPointsForMatchWin(Float roundRobinPointsForMatchWin) {
            this.tournament.rr_pts_for_game_win = roundRobinPointsForMatchWin;
            return this;
        }

        public TournamentManager roundRobinPointsForMatchTie(Float roundRobinPointsForMatchTie) {
            this.tournament.rr_pts_for_game_tie = roundRobinPointsForMatchTie;
            return this;
        }

        public TournamentManager acceptAttachments(Boolean acceptAttachments) {
            this.tournament.accept_attachments = acceptAttachments;
            return this;
        }

        public TournamentManager hideForum(Boolean hideForum) {
            this.tournament.hide_forum = hideForum;
            return this;
        }

        public TournamentManager showRounds(Boolean showRounds) {
            this.tournament.show_rounds = showRounds;
            return this;
        }

        public TournamentManager privateOnly(Boolean privateOnly) {
            this.tournament.privatee = privateOnly;
            return this;
        }

        public TournamentManager notifyUsersWhenMatchesOpen(Boolean notifyUsersWhenMatchesOpen) {
            this.tournament.notify_users_when_matches_open = notifyUsersWhenMatchesOpen;
            return this;
        }

        public TournamentManager notifyUsersWhenTheTournamentEnds(Boolean notifyUsersWhenTheTournamentEnds) {
            this.tournament.notify_users_when_the_tournament_ends = notifyUsersWhenTheTournamentEnds;
            return this;
        }

        public TournamentManager sequentialPairings(Boolean sequentialPairings) {
            this.tournament.sequential_pairings = sequentialPairings;
            return this;
        }

        public TournamentManager signupCap(Integer signupCap) {
            this.tournament.signup_cap = signupCap;
            return this;
        }

        public TournamentManager startAt(OffsetDateTime startAt) {
            this.tournament.start_at = startAt;
            return this;
        }

        public TournamentManager checkInDuration(Long checkInDuration) {
            this.tournament.check_in_duration = checkInDuration;
            return this;
        }

        public TournamentManager grandFinalsModifier(GrandFinalsModifier grandFinalsModifier) {
            this.tournament.grand_finals_modifier = grandFinalsModifier;
            return this;
        }

        //        public TournamentUpdater tieBreaks(List<TieBreak> tieBreaks) {
        //            this.tournament.tieBreaks = tieBreaks;
        //            return this;
        //        }
        //
        //        public TournamentUpdater gameName(String gameName) {
        //            this.tournament.gameName = gameName;
        //            return this;
        //        }

        public static class TournamentChanges {
            private String name;
            private TournamentType tournament_type;
            private String url;
            private String subdomain;
            private String description;
            private Boolean open_signup;
            private Boolean hold_third_place_match;
            private Float pts_for_match_win;
            private Float pts_for_match_tie;
            private Float pts_for_game_win;
            private Float pts_for_game_tie;
            private Float pts_for_bye;
            private Integer swiss_rounds;
            private RankedBy ranked_by;
            private Float rr_pts_for_match_win;
            private Float rr_pts_for_match_tie;
            private Float rr_pts_for_game_win;
            private Float rr_pts_for_game_tie;
            private Boolean accept_attachments;
            private Boolean hide_forum;
            private Boolean show_rounds;

            @SerializedName("private")
            private Boolean privatee;

            private Boolean notify_users_when_matches_open;
            private Boolean notify_users_when_the_tournament_ends;
            private Boolean sequential_pairings;
            private Integer signup_cap;
            private OffsetDateTime start_at;
            private Long check_in_duration;
            private GrandFinalsModifier grand_finals_modifier;
         //   private List<TieBreak> tieBreaks;
         //   private String gameName;
        }
    }

}
