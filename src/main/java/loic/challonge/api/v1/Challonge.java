package loic.challonge.api.v1;

import loic.challonge.api.exception.DataAccessException;
import loic.challonge.api.mapper.Service;
import loic.challonge.api.mapper.WrapperParticipant;
import loic.challonge.api.v1.model.Tournament;
import loic.challonge.api.mapper.WrapperTournament;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.stream.Collectors;

import static loic.challonge.api.mapper.JSON.CHALLONGEJSON;

public class Challonge extends loic.challonge.api.Challonge {

    public static String BASE_URL_V1 = "https://api.challonge.com/v1";

    public Challonge(String username, String apikey) {
        super(username, apikey);
    }

    public List<Tournament> getTournaments() throws DataAccessException {
        return Service.GET_LIST(WrapperTournament[].class, this, BASE_URL_V1 + "/tournaments.json" + "?api_key=" + apikey).stream()
                .map(WrapperTournament::getTournament).collect(Collectors.toList());
     }

    public Tournament getTournament(String tournamentid) throws DataAccessException {
        return getTournament(tournamentid, false, false);
    }

    public Tournament getTournament(String tournamentid, boolean includeParticipants, boolean includeMatches) throws DataAccessException {
        return Service.GET(WrapperTournament.class, this, BASE_URL_V1 + "/tournaments/" + tournamentid + ".json"
                + "?api_key=" + apikey
                + "&include_participants=" + (includeParticipants ? 1 : 0)
                + "&include_matches=" + (includeMatches ? 1 : 0)).getTournament();
    }

    public Tournament createTournament(Tournament.TournamentManager manager) throws DataAccessException {
        return Service.POST(WrapperTournament.class, this, BASE_URL_V1 + "/tournaments.json"
                + "?api_key=" + apikey, manager).getTournament();
    }


}
