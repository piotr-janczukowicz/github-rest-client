package io.github.piotr_janczukowicz.github.api.activity;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubAuthorAssociation;
import io.github.piotr_janczukowicz.github.api.common.GitHubReactionRollup;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCommitCommentEventComment(
        @Nullable String htmlUrl,
        @Nullable String url,
        @Nullable Long id,
        @Nullable String nodeId,
        @Nullable String body,
        @Nullable String path,
        @Nullable Integer position,
        @Nullable Integer line,
        @Nullable String commitId,
        @Nullable GitHubSimpleUser user,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable GitHubReactionRollup reactions,
        @Nullable GitHubAuthorAssociation authorAssociation) {}
