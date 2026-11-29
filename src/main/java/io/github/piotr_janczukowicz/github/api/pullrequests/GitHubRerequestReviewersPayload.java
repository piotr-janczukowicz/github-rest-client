package io.github.piotr_janczukowicz.github.api.pullrequests;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.GhesVersions;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES})
@GhesVersions(since = "3.23")
@RecordBuilder
public record GitHubRerequestReviewersPayload(
        @Nullable List<String> reviewers, @Nullable List<String> teamReviewers) {
    public GitHubRerequestReviewersPayload {
        reviewers = ListUtils.copy(reviewers);
        teamReviewers = ListUtils.copy(teamReviewers);
        if (reviewers == null && teamReviewers == null) {
            throw new IllegalArgumentException("at least one of reviewers or teamReviewers is required");
        }
    }
}
