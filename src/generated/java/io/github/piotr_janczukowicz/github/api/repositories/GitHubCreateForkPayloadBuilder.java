package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateForkPayloadBuilder {

    private String organization;
    private String name;
    private Boolean defaultBranchOnly;

    private GitHubCreateForkPayloadBuilder() {}

    public static GitHubCreateForkPayloadBuilder builder() {
        return new GitHubCreateForkPayloadBuilder();
    }

    public static GitHubCreateForkPayloadBuilder builder(final GitHubCreateForkPayload from) {
        return new GitHubCreateForkPayloadBuilder()
                .organization(from.organization())
                .name(from.name())
                .defaultBranchOnly(from.defaultBranchOnly());
    }

    public GitHubCreateForkPayloadBuilder organization(final String organization) {
        this.organization = organization;
        return this;
    }

    public GitHubCreateForkPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateForkPayloadBuilder defaultBranchOnly(final Boolean defaultBranchOnly) {
        this.defaultBranchOnly = defaultBranchOnly;
        return this;
    }

    public GitHubCreateForkPayload build() {
        return new GitHubCreateForkPayload(organization, name, defaultBranchOnly);
    }
}
