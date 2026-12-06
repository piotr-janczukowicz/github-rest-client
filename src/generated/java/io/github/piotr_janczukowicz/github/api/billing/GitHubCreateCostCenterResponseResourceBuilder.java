package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateCostCenterResponseResourceBuilder {

    private String type;
    private String name;

    private GitHubCreateCostCenterResponseResourceBuilder() {}

    public static GitHubCreateCostCenterResponseResourceBuilder builder() {
        return new GitHubCreateCostCenterResponseResourceBuilder();
    }

    public static GitHubCreateCostCenterResponseResourceBuilder builder(final GitHubCreateCostCenterResponseResource from) {
        return new GitHubCreateCostCenterResponseResourceBuilder()
                .type(from.type())
                .name(from.name());
    }

    public GitHubCreateCostCenterResponseResourceBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubCreateCostCenterResponseResourceBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateCostCenterResponseResource build() {
        return new GitHubCreateCostCenterResponseResource(type, name);
    }
}
