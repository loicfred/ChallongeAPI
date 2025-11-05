package loic.challonge.api.v2.model;

import java.time.OffsetDateTime;
import java.util.List;

public class Round {
    private Long id;
    private String stage_type;
    private Long stage_id;
    private Integer number;
    private String title;
    private String description;
    private Integer best_of;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;
    private Integer group_index;
    private List<String> title_lines;
    private String href;
}