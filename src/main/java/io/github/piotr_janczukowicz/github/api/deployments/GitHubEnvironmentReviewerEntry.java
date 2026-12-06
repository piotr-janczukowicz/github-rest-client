package io.github.piotr_janczukowicz.github.api.deployments;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.common.GitHubDeploymentReviewerType;
import io.github.piotr_janczukowicz.github.api.common.GitHubEnvironmentReviewer;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubEnvironmentReviewerEntry(
        @Nullable GitHubDeploymentReviewerType type,
        @Nullable GitHubEnvironmentReviewer reviewer) {}
