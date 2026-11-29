package io.github.piotr_janczukowicz.github.api.pullrequests;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubRemoveReviewersPayload(
        List<String> reviewers, @Nullable List<String> teamReviewers) {
    public GitHubRemoveReviewersPayload {
        reviewers = ListUtils.copyOf(reviewers, "reviewers");
        teamReviewers = ListUtils.copy(teamReviewers);
    }
}
