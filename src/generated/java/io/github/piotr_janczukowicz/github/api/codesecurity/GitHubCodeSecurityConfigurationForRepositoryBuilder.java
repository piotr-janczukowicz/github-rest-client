package io.github.piotr_janczukowicz.github.api.codesecurity;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCodeSecurityConfigurationForRepositoryBuilder {

    private GitHubCodeSecurityAttachmentStatus status;
    private GitHubCodeSecurityConfiguration configuration;

    private GitHubCodeSecurityConfigurationForRepositoryBuilder() {}

    public static GitHubCodeSecurityConfigurationForRepositoryBuilder builder() {
        return new GitHubCodeSecurityConfigurationForRepositoryBuilder();
    }

    public static GitHubCodeSecurityConfigurationForRepositoryBuilder builder(final GitHubCodeSecurityConfigurationForRepository from) {
        return new GitHubCodeSecurityConfigurationForRepositoryBuilder()
                .status(from.status())
                .configuration(from.configuration());
    }

    public GitHubCodeSecurityConfigurationForRepositoryBuilder status(final GitHubCodeSecurityAttachmentStatus status) {
        this.status = status;
        return this;
    }

    public GitHubCodeSecurityConfigurationForRepositoryBuilder configuration(final GitHubCodeSecurityConfiguration configuration) {
        this.configuration = configuration;
        return this;
    }

    public GitHubCodeSecurityConfigurationForRepository build() {
        return new GitHubCodeSecurityConfigurationForRepository(status, configuration);
    }
}
