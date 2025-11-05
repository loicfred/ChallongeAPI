package loic.challonge.api.v1.model;

import loic.challonge.api.mapper.Service;
import loic.challonge.api.exception.DataAccessException;
import loic.challonge.api.mapper.ChallongeAccountLink;
import loic.challonge.api.mapper.WrapperAttachment;
import loic.challonge.api.mapper.WrapperMatch;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.time.OffsetDateTime;
import java.util.stream.Collectors;

import static loic.challonge.api.mapper.JSON.CHALLONGEJSON;
import static loic.challonge.api.v1.Challonge.BASE_URL_V1;

public class Attachment extends ChallongeAccountLink {

    public transient Match parentMatch;

    private Long id;
    private Long match_id;
    private Long user_id;
    private String description;
    private String url;
    private String original_file_name;
    private OffsetDateTime created_at;
    private OffsetDateTime updated_at;
    private String asset_file_name;
    private String asset_content_type;
    private Long asset_file_size;
    private String asset_url;

    public Long getId() {
        return id;
    }

    public Long getMatchId() {
        return match_id;
    }

    public Long getUserId() {
        return user_id;
    }

    public String getDescription() {
        return description;
    }

    public String getUrl() {
        return url;
    }

    public String getOriginalFileName() {
        return original_file_name;
    }

    public OffsetDateTime getCreatedAt() {
        return created_at;
    }

    public OffsetDateTime getUpdatedAt() {
        return updated_at;
    }

    public String getAssetFileName() {
        return asset_file_name;
    }

    public String getAssetContentType() {
        return asset_content_type;
    }

    public Long getAssetFileSize() {
        return asset_file_size;
    }

    public String getAssetUrl() {
        return asset_url;
    }


    public Match getParentMatch() {
        return parentMatch;
    }


    public Attachment updateAttachment(AttachmentManager manager) throws DataAccessException {
        return Service.PUT(WrapperAttachment.class, challonge, BASE_URL_V1 + "/tournaments/" + getParentMatch().getParentTournament().getId() + "/matches/" + getParentMatch().getId() + "/attachments/" + getId() + ".json"
                + "?api_key=" + challonge.getApikey(), manager).getAttachment();
    }
    public boolean deleteAttachment() throws DataAccessException {
        return Service.DELETE(WrapperAttachment.class, challonge, BASE_URL_V1 + "/tournaments/" + getParentMatch().getParentTournament().getId() + "/matches/" + getParentMatch().getId() + "/attachments/" + getId() + ".json"
                + "?api_key=" + challonge.getApikey(), null).getAttachment() != null;
    }


    public AttachmentManager getManager() {
        return new AttachmentManager();
    }

    public static class AttachmentManager {
        private final AttachmentChanges attachment = new AttachmentChanges();

        public AttachmentManager() {}

        public AttachmentManager asset(File attachment) {
            this.attachment.asset = attachment;
            return this;
        }

        public AttachmentManager url(String url) {
            this.attachment.url = url;
            return this;
        }

        public AttachmentManager description(String description) {
            this.attachment.description = description;
            return this;
        }


        public static class AttachmentChanges {
            private File asset;
            private String url;
            private String description;
        }
    }
}
