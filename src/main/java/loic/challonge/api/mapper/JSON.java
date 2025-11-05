package loic.challonge.api.mapper;

import loic.challonge.api.v1.model.enumeration.*;
import com.google.gson.*;

import java.lang.reflect.Type;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;

public class JSON {

    public static final Gson CHALLONGEJSON = new GsonBuilder()
            .registerTypeAdapter(OffsetDateTime.class, new OffsetDateTimeAdapter())
            .registerTypeAdapter(TournamentState.class, new TournamentStateDeserializer())
            .registerTypeAdapter(GrandFinalsModifier.class, new GrandFinalsModifierDeserializer())
            .registerTypeAdapter(RankedBy.class, new RankedByDeserializer())
            .registerTypeAdapter(TieBreak.class, new TieBreakDeserializer())
            .registerTypeAdapter(TournamentType.class, new TournamentTypeDeserializer())
            .registerTypeAdapter(MatchState.class, new MatchStateDeserializer())
            .setPrettyPrinting().create();

    private static class OffsetDateTimeAdapter implements JsonSerializer<OffsetDateTime>, JsonDeserializer<OffsetDateTime> {
        private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ISO_OFFSET_DATE_TIME;

        @Override
        public JsonElement serialize(OffsetDateTime src, Type typeOfSrc, JsonSerializationContext context) {
            return context.serialize(src.format(FORMATTER));
        }

        @Override
        public OffsetDateTime deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
            return OffsetDateTime.parse(json.getAsString(), FORMATTER);
        }
    }
    private static class TournamentStateDeserializer implements JsonDeserializer<TournamentState> {

        @Override
        public TournamentState deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
            String enumValue = json.getAsString().toUpperCase().replaceAll(" ", "_"); // Convert to uppercase
            return TournamentState.valueOf(enumValue);
        }
    }
    private static class GrandFinalsModifierDeserializer implements JsonDeserializer<GrandFinalsModifier> {

        @Override
        public GrandFinalsModifier deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
            String enumValue = json.getAsString().toUpperCase().replaceAll(" ", "_"); // Convert to uppercase
            return GrandFinalsModifier.valueOf(enumValue);
        }
    }
    private static class RankedByDeserializer implements JsonDeserializer<RankedBy> {

        @Override
        public RankedBy deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
            String enumValue = json.getAsString().toUpperCase().replaceAll(" ", "_"); // Convert to uppercase
            return RankedBy.valueOf(enumValue);
        }
    }
    private static class TieBreakDeserializer implements JsonDeserializer<TieBreak> {

        @Override
        public TieBreak deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
            String enumValue = json.getAsString().toUpperCase().replaceAll(" ", "_"); // Convert to uppercase
            return TieBreak.valueOf(enumValue);
        }
    }
    private static class TournamentTypeDeserializer implements JsonDeserializer<TournamentType> {

        @Override
        public TournamentType deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
            String enumValue = json.getAsString().toUpperCase().replaceAll(" ", "_"); // Convert to uppercase
            return TournamentType.valueOf(enumValue);
        }
    }
    private static class MatchStateDeserializer implements JsonDeserializer<MatchState> {

        @Override
        public MatchState deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
            String enumValue = json.getAsString().toUpperCase().replaceAll(" ", "_"); // Convert to uppercase
            return MatchState.valueOf(enumValue);
        }
    }
}
