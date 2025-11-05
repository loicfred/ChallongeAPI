package loic.challonge.api.mapper;

import loic.challonge.api.Challonge;
import loic.challonge.api.exception.DataAccessException;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

import static loic.challonge.api.mapper.JSON.CHALLONGEJSON;


public class Service {

    public static <T extends ChallongeAccountLink> T GET(Class<T> wrapperClass, Challonge account, String url) throws DataAccessException {
        try {
            URL URL = new URL(url);
            HttpURLConnection con = (HttpURLConnection) URL.openConnection();
            con.setRequestProperty("Content-Type", "application/json");
            con.setRequestMethod("GET");
            int responseCode = con.getResponseCode();
            if (responseCode == HttpURLConnection.HTTP_OK) {
                try (BufferedReader out = new BufferedReader(new InputStreamReader(con.getInputStream()))) {
                    T T = CHALLONGEJSON.fromJson(out, wrapperClass);
                    T.setChallonge(account);
                    return T;
                }
            } else {
                try (BufferedReader errorReader = new BufferedReader(new InputStreamReader(con.getErrorStream()))) {
                    throw new DataAccessException("Request failed with code " + responseCode + ": " + errorReader.lines().collect(Collectors.joining("\n")));
                }
            }
        } catch (IOException e) {
            throw new DataAccessException("Request failed with code 500: " + e.getMessage());
        }
    }
    public static <T extends ChallongeAccountLink> List<T> GET_LIST(Class<T[]> wrapperClass, Challonge account, String url) throws DataAccessException {
        try {
            URL URL = new URL(url);
            HttpURLConnection con = (HttpURLConnection) URL.openConnection();
            con.setRequestProperty("Content-Type", "application/json");
            con.setRequestMethod("GET");
            int responseCode = con.getResponseCode();
            if (responseCode == HttpURLConnection.HTTP_OK) {
                try (BufferedReader out = new BufferedReader(new InputStreamReader(con.getInputStream()))) {
                    T[] T = CHALLONGEJSON.fromJson(out, wrapperClass);
                    for (T t : T) t.setChallonge(account);
                    return Arrays.stream(T).collect(Collectors.toList());
                }
            } else {
                try (BufferedReader errorReader = new BufferedReader(new InputStreamReader(con.getErrorStream()))) {
                    throw new DataAccessException("Request failed with code " + responseCode + ": " + errorReader.lines().collect(Collectors.joining("\n")));
                }
            }
        } catch (IOException e) {
            throw new DataAccessException("Request failed with code 500: " + e.getMessage());
        }
    }

    public static <T extends ChallongeAccountLink> T POST(Class<T> wrapperClass, Challonge account, String url, Object payload) throws DataAccessException {
        try {
            URL URL = new URL(url);
            HttpURLConnection con = (HttpURLConnection) URL.openConnection();
            con.setRequestMethod("POST");
            return sendDataThenProcess(wrapperClass, account, payload, con);
        } catch (IOException e) {
            throw new DataAccessException("Request failed with code 500: " + e.getMessage());
        }
    }
    public static <T extends ChallongeAccountLink> List<T> POST_LIST(Class<T[]> wrapperClass, Challonge account, String url, Object payload) throws DataAccessException {
        try {
            URL URL = new URL(url);
            HttpURLConnection con = (HttpURLConnection) URL.openConnection();
            con.setRequestMethod("POST");
            return sendDataThenProcessList(wrapperClass, account, payload, con);
        } catch (IOException e) {
            throw new DataAccessException("Request failed with code 500: " + e.getMessage());
        }
    }
    public static <T extends ChallongeAccountLink> T PUT(Class<T> wrapperClass, Challonge account, String url, Object payload) throws DataAccessException {
        try {
            URL URL = new URL(url);
            HttpURLConnection con = (HttpURLConnection) URL.openConnection();
            con.setRequestMethod("PUT");
            return sendDataThenProcess(wrapperClass, account, payload, con);
        } catch (IOException e) {
            throw new DataAccessException("Request failed with code 500: " + e.getMessage());
        }
    }
    public static <T extends ChallongeAccountLink> List<T> PUT_LIST(Class<T[]> wrapperClass, Challonge account, String url, Object payload) throws DataAccessException {
        try {
            URL URL = new URL(url);
            HttpURLConnection con = (HttpURLConnection) URL.openConnection();
            con.setRequestMethod("PUT");
            return sendDataThenProcessList(wrapperClass, account, payload, con);
        } catch (IOException e) {
            throw new DataAccessException("Request failed with code 500: " + e.getMessage());
        }
    }
    public static <T extends ChallongeAccountLink> T DELETE(Class<T> wrapperClass, Challonge account, String url, Object payload) throws DataAccessException {
        try {
            URL URL = new URL(url);
            HttpURLConnection con = (HttpURLConnection) URL.openConnection();
            con.setRequestMethod("DELETE");
            return sendDataThenProcess(wrapperClass, account, payload, con);
        } catch (IOException e) {
            throw new DataAccessException("Request failed with code 500: " + e.getMessage());
        }
    }
    public static <T extends ChallongeAccountLink> List<T> DELETE_LIST(Class<T[]> wrapperClass, Challonge account, String url, Object payload) throws DataAccessException {
        try {
            URL URL = new URL(url);
            HttpURLConnection con = (HttpURLConnection) URL.openConnection();
            con.setRequestMethod("DELETE");
            return sendDataThenProcessList(wrapperClass, account, payload, con);
        } catch (IOException e) {
            throw new DataAccessException("Request failed with code 500: " + e.getMessage());
        }
    }

    private static <T extends ChallongeAccountLink> T sendDataThenProcess(Class<T> wrapperClass, Challonge account, Object payload, HttpURLConnection con) throws IOException, DataAccessException {
        con.setRequestProperty("Content-Type", "application/json");
        con.setDoOutput(true);

        // Send the data
        try (OutputStream os = con.getOutputStream()) {
            if (payload == null) {
                os.write(new byte[0]);
            } else {
                byte[] input = CHALLONGEJSON.toJson(payload).getBytes(StandardCharsets.UTF_8);
                os.write(input, 0, input.length);
            }
        }

        int responseCode = con.getResponseCode();
        if (responseCode == HttpURLConnection.HTTP_OK) {
            try (BufferedReader out = new BufferedReader(new InputStreamReader(con.getInputStream()))) {
                T T = CHALLONGEJSON.fromJson(out, wrapperClass);
                T.setChallonge(account);
                return T;
            }
        } else {
            try (BufferedReader errorReader = new BufferedReader(new InputStreamReader(con.getErrorStream()))) {
                String errorResponse = errorReader.lines().collect(Collectors.joining("\n"));
                throw new DataAccessException("Request failed with code " + responseCode + ": " + errorResponse);
            }
        }
    }
    private static <T extends ChallongeAccountLink> List<T> sendDataThenProcessList(Class<T[]> wrapperClass, Challonge account, Object payload, HttpURLConnection con) throws IOException, DataAccessException {
        con.setRequestProperty("Content-Type", "application/json");
        con.setDoOutput(true);

        // Send the data
        try (OutputStream os = con.getOutputStream()) {
            if (payload == null) {
                os.write(new byte[0]);
            } else {
                byte[] input = CHALLONGEJSON.toJson(payload).getBytes(StandardCharsets.UTF_8);
                os.write(input, 0, input.length);
            }
        }

        int responseCode = con.getResponseCode();
        if (responseCode == HttpURLConnection.HTTP_OK) {
            try (BufferedReader out = new BufferedReader(new InputStreamReader(con.getInputStream()))) {
                T[] T = CHALLONGEJSON.fromJson(out, wrapperClass);
                for (T t : T) t.setChallonge(account);
                return Arrays.stream(T).collect(Collectors.toList());
            }
        } else {
            try (BufferedReader errorReader = new BufferedReader(new InputStreamReader(con.getErrorStream()))) {
                String errorResponse = errorReader.lines().collect(Collectors.joining("\n"));
                throw new DataAccessException("Request failed with code " + responseCode + ": " + errorResponse);
            }
        }
    }
}
