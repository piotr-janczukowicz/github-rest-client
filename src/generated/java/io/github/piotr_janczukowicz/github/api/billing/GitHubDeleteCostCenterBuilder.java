package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubDeleteCostCenterBuilder {

    private String message;
    private String id;
    private String name;
    private GitHubDeleteCostCenterState costCenterState;

    private GitHubDeleteCostCenterBuilder() {}

    public static GitHubDeleteCostCenterBuilder builder() {
        return new GitHubDeleteCostCenterBuilder();
    }

    public static GitHubDeleteCostCenterBuilder builder(final GitHubDeleteCostCenter from) {
        return new GitHubDeleteCostCenterBuilder()
                .message(from.message())
                .id(from.id())
                .name(from.name())
                .costCenterState(from.costCenterState());
    }

    public GitHubDeleteCostCenterBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubDeleteCostCenterBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubDeleteCostCenterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubDeleteCostCenterBuilder costCenterState(final GitHubDeleteCostCenterState costCenterState) {
        this.costCenterState = costCenterState;
        return this;
    }

    public GitHubDeleteCostCenter build() {
        return new GitHubDeleteCostCenter(message, id, name, costCenterState);
    }
}
