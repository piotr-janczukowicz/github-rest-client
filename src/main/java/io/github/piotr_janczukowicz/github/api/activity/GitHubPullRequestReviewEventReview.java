package io.github.piotr_janczukowicz.github.api.activity;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubAuthorAssociation;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubPullRequestReviewEventReview(
        @Nullable Long id,
        @Nullable String nodeId,
        @Nullable GitHubSimpleUser user,
        @Nullable String body,
        @Nullable String commitId,

        @Nullable Instant submittedAt,

        @Nullable String state,
        @Nullable String htmlUrl,
        @Nullable String pullRequestUrl,
        @JsonProperty("_links") @Nullable GitHubPullRequestReviewEventReviewLinks links,

        @Nullable Instant updatedAt,

        @Nullable GitHubAuthorAssociation authorAssociation) {}
