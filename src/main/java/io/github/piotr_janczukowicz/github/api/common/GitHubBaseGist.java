package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@RecordBuilder
public record GitHubBaseGist(
        String url,
        String forksUrl,
        String commitsUrl,
        String id,
        String nodeId,
        String gitPullUrl,
        String gitPushUrl,
        String htmlUrl,
        Map<String, GitHubBaseGistFile> files,
        @JsonProperty("public") boolean isPublic,
        Instant createdAt,
        Instant updatedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String description,
        int comments,
        @Nullable Boolean commentsEnabled,
        String commentsUrl,
        @Nullable GitHubSimpleUser owner,
        @Nullable Boolean truncated)
        implements GitHubPublicMonitoringAlertGist {
    public GitHubBaseGist {
        requireNonNull(url, "url");
        requireNonNull(forksUrl, "forksUrl");
        requireNonNull(commitsUrl, "commitsUrl");
        requireNonNull(id, "id");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(gitPullUrl, "gitPullUrl");
        requireNonNull(gitPushUrl, "gitPushUrl");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(files, "files");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(commentsUrl, "commentsUrl");
    }
}
