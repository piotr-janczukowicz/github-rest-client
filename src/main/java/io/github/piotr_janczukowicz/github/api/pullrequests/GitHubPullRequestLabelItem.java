package io.github.piotr_janczukowicz.github.api.pullrequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubPullRequestLabelItem(
        long id,
        String nodeId,
        String url,
        String name,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String description,
        String color,
        @JsonProperty("default") boolean defaultLabel,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubSimpleUser archivedBy,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant archivedAt) {
    public GitHubPullRequestLabelItem {
        requireNonNull(nodeId, "nodeId");
        requireNonNull(url, "url");
        requireNonNull(name, "name");
        requireNonNull(color, "color");
    }
}
