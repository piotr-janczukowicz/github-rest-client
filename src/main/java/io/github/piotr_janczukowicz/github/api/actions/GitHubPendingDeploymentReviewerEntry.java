package io.github.piotr_janczukowicz.github.api.actions;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.common.GitHubDeploymentReviewerType;
import io.github.piotr_janczukowicz.github.api.common.GitHubPendingDeploymentReviewer;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubPendingDeploymentReviewerEntry(
        @Nullable GitHubDeploymentReviewerType type,
        @Nullable GitHubPendingDeploymentReviewer reviewer) {}
