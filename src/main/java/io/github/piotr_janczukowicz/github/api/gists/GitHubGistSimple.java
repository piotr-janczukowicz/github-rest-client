package io.github.piotr_janczukowicz.github.api.gists;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubGistSimple(
        @Nullable GitHubGistSimpleForkOf forkOf,
        @Nullable String url,
        @Nullable String forksUrl,
        @Nullable String commitsUrl,
        @Nullable String id,
        @Nullable String nodeId,
        @Nullable String gitPullUrl,
        @Nullable String gitPushUrl,
        @Nullable String htmlUrl,
        @Nullable Map<String, @Nullable GitHubGistSimpleFile> files,
        @JsonProperty("public") @Nullable Boolean isPublic,

        @Nullable Instant createdAt,

        @Nullable Instant updatedAt,

        @Nullable String description,
        @Nullable Integer comments,
        @Nullable Boolean commentsEnabled,
        @Nullable String user,
        @Nullable String commentsUrl,
        @Nullable GitHubSimpleUser owner,
        @Nullable Boolean truncated) {}
