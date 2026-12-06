package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAddResourceToCostCenterResponseReassignedResourceBuilder {

    private String resourceType;
    private String name;
    private String previousCostCenter;

    private GitHubAddResourceToCostCenterResponseReassignedResourceBuilder() {}

    public static GitHubAddResourceToCostCenterResponseReassignedResourceBuilder builder() {
        return new GitHubAddResourceToCostCenterResponseReassignedResourceBuilder();
    }

    public static GitHubAddResourceToCostCenterResponseReassignedResourceBuilder builder(final GitHubAddResourceToCostCenterResponseReassignedResource from) {
        return new GitHubAddResourceToCostCenterResponseReassignedResourceBuilder()
                .resourceType(from.resourceType())
                .name(from.name())
                .previousCostCenter(from.previousCostCenter());
    }

    public GitHubAddResourceToCostCenterResponseReassignedResourceBuilder resourceType(final String resourceType) {
        this.resourceType = resourceType;
        return this;
    }

    public GitHubAddResourceToCostCenterResponseReassignedResourceBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubAddResourceToCostCenterResponseReassignedResourceBuilder previousCostCenter(final String previousCostCenter) {
        this.previousCostCenter = previousCostCenter;
        return this;
    }

    public GitHubAddResourceToCostCenterResponseReassignedResource build() {
        return new GitHubAddResourceToCostCenterResponseReassignedResource(resourceType, name, previousCostCenter);
    }
}
