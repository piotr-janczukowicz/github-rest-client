package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubLiveMigrationCreatePayloadBuilder {

    private String sourceOrganizationLogin;
    private String sourceRepositoryName;
    private String targetOrganizationLogin;
    private String targetRepositoryName;
    private String targetApiEndpoint;
    private String patName;
    private GitHubLiveMigrationCreatePayloadTargetVisibility targetVisibility;

    private GitHubLiveMigrationCreatePayloadBuilder() {}

    public static GitHubLiveMigrationCreatePayloadBuilder builder() {
        return new GitHubLiveMigrationCreatePayloadBuilder();
    }

    public static GitHubLiveMigrationCreatePayloadBuilder builder(final GitHubLiveMigrationCreatePayload from) {
        return new GitHubLiveMigrationCreatePayloadBuilder()
                .sourceOrganizationLogin(from.sourceOrganizationLogin())
                .sourceRepositoryName(from.sourceRepositoryName())
                .targetOrganizationLogin(from.targetOrganizationLogin())
                .targetRepositoryName(from.targetRepositoryName())
                .targetApiEndpoint(from.targetApiEndpoint())
                .patName(from.patName())
                .targetVisibility(from.targetVisibility());
    }

    public GitHubLiveMigrationCreatePayloadBuilder sourceOrganizationLogin(final String sourceOrganizationLogin) {
        this.sourceOrganizationLogin = sourceOrganizationLogin;
        return this;
    }

    public GitHubLiveMigrationCreatePayloadBuilder sourceRepositoryName(final String sourceRepositoryName) {
        this.sourceRepositoryName = sourceRepositoryName;
        return this;
    }

    public GitHubLiveMigrationCreatePayloadBuilder targetOrganizationLogin(final String targetOrganizationLogin) {
        this.targetOrganizationLogin = targetOrganizationLogin;
        return this;
    }

    public GitHubLiveMigrationCreatePayloadBuilder targetRepositoryName(final String targetRepositoryName) {
        this.targetRepositoryName = targetRepositoryName;
        return this;
    }

    public GitHubLiveMigrationCreatePayloadBuilder targetApiEndpoint(final String targetApiEndpoint) {
        this.targetApiEndpoint = targetApiEndpoint;
        return this;
    }

    public GitHubLiveMigrationCreatePayloadBuilder patName(final String patName) {
        this.patName = patName;
        return this;
    }

    public GitHubLiveMigrationCreatePayloadBuilder targetVisibility(final GitHubLiveMigrationCreatePayloadTargetVisibility targetVisibility) {
        this.targetVisibility = targetVisibility;
        return this;
    }

    public GitHubLiveMigrationCreatePayload build() {
        return new GitHubLiveMigrationCreatePayload(sourceOrganizationLogin, sourceRepositoryName, targetOrganizationLogin, targetRepositoryName, targetApiEndpoint, patName, targetVisibility);
    }
}
