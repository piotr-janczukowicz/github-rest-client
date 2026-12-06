package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetAllCostCentersCostCenterResourceBuilder {

    private String type;
    private String name;

    private GitHubGetAllCostCentersCostCenterResourceBuilder() {}

    public static GitHubGetAllCostCentersCostCenterResourceBuilder builder() {
        return new GitHubGetAllCostCentersCostCenterResourceBuilder();
    }

    public static GitHubGetAllCostCentersCostCenterResourceBuilder builder(final GitHubGetAllCostCentersCostCenterResource from) {
        return new GitHubGetAllCostCentersCostCenterResourceBuilder()
                .type(from.type())
                .name(from.name());
    }

    public GitHubGetAllCostCentersCostCenterResourceBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubGetAllCostCentersCostCenterResourceBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubGetAllCostCentersCostCenterResource build() {
        return new GitHubGetAllCostCentersCostCenterResource(type, name);
    }
}
