package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetCostCenterResourceBuilder {

    private String type;
    private String name;

    private GitHubGetCostCenterResourceBuilder() {}

    public static GitHubGetCostCenterResourceBuilder builder() {
        return new GitHubGetCostCenterResourceBuilder();
    }

    public static GitHubGetCostCenterResourceBuilder builder(final GitHubGetCostCenterResource from) {
        return new GitHubGetCostCenterResourceBuilder()
                .type(from.type())
                .name(from.name());
    }

    public GitHubGetCostCenterResourceBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubGetCostCenterResourceBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubGetCostCenterResource build() {
        return new GitHubGetCostCenterResource(type, name);
    }
}
