package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRemoveResourceFromCostCenterResponseBuilder {

    private String message;

    private GitHubRemoveResourceFromCostCenterResponseBuilder() {}

    public static GitHubRemoveResourceFromCostCenterResponseBuilder builder() {
        return new GitHubRemoveResourceFromCostCenterResponseBuilder();
    }

    public static GitHubRemoveResourceFromCostCenterResponseBuilder builder(final GitHubRemoveResourceFromCostCenterResponse from) {
        return new GitHubRemoveResourceFromCostCenterResponseBuilder()
                .message(from.message());
    }

    public GitHubRemoveResourceFromCostCenterResponseBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubRemoveResourceFromCostCenterResponse build() {
        return new GitHubRemoveResourceFromCostCenterResponse(message);
    }
}
