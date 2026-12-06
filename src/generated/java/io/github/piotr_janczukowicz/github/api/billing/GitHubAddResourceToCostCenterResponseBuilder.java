package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAddResourceToCostCenterResponseBuilder {

    private String message;
    private List<GitHubAddResourceToCostCenterResponseReassignedResource> reassignedResources;

    private GitHubAddResourceToCostCenterResponseBuilder() {}

    public static GitHubAddResourceToCostCenterResponseBuilder builder() {
        return new GitHubAddResourceToCostCenterResponseBuilder();
    }

    public static GitHubAddResourceToCostCenterResponseBuilder builder(final GitHubAddResourceToCostCenterResponse from) {
        return new GitHubAddResourceToCostCenterResponseBuilder()
                .message(from.message())
                .reassignedResources(from.reassignedResources());
    }

    public GitHubAddResourceToCostCenterResponseBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubAddResourceToCostCenterResponseBuilder reassignedResources(final List<GitHubAddResourceToCostCenterResponseReassignedResource> reassignedResources) {
        this.reassignedResources = reassignedResources;
        return this;
    }

    public GitHubAddResourceToCostCenterResponse build() {
        return new GitHubAddResourceToCostCenterResponse(message, reassignedResources);
    }
}
