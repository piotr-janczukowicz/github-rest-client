package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateCostCenterResourceBuilder {

    private String type;
    private String name;

    private GitHubUpdateCostCenterResourceBuilder() {}

    public static GitHubUpdateCostCenterResourceBuilder builder() {
        return new GitHubUpdateCostCenterResourceBuilder();
    }

    public static GitHubUpdateCostCenterResourceBuilder builder(final GitHubUpdateCostCenterResource from) {
        return new GitHubUpdateCostCenterResourceBuilder()
                .type(from.type())
                .name(from.name());
    }

    public GitHubUpdateCostCenterResourceBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubUpdateCostCenterResourceBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateCostCenterResource build() {
        return new GitHubUpdateCostCenterResource(type, name);
    }
}
