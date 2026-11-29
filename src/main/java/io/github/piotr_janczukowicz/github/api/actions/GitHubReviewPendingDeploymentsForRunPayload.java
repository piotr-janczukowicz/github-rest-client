package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubReviewPendingDeploymentsForRunPayload(
        List<Long> environmentIds, GitHubReviewCustomGatesState state, String comment) {
    public GitHubReviewPendingDeploymentsForRunPayload {
        environmentIds = ListUtils.copyOf(environmentIds, "environmentIds");
        requireNonNull(state, "state");
        requireNonNull(comment, "comment");
    }
}
