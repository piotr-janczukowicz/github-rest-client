package io.github.piotr_janczukowicz.github.api.codesecurity;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleRepository;

@Generated
public final class GitHubCodeSecurityConfigurationRepositoriesBuilder {

    private GitHubCodeSecurityAttachmentStatus status;
    private GitHubSimpleRepository repository;

    private GitHubCodeSecurityConfigurationRepositoriesBuilder() {}

    public static GitHubCodeSecurityConfigurationRepositoriesBuilder builder() {
        return new GitHubCodeSecurityConfigurationRepositoriesBuilder();
    }

    public static GitHubCodeSecurityConfigurationRepositoriesBuilder builder(final GitHubCodeSecurityConfigurationRepositories from) {
        return new GitHubCodeSecurityConfigurationRepositoriesBuilder()
                .status(from.status())
                .repository(from.repository());
    }

    public GitHubCodeSecurityConfigurationRepositoriesBuilder status(final GitHubCodeSecurityAttachmentStatus status) {
        this.status = status;
        return this;
    }

    public GitHubCodeSecurityConfigurationRepositoriesBuilder repository(final GitHubSimpleRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubCodeSecurityConfigurationRepositories build() {
        return new GitHubCodeSecurityConfigurationRepositories(status, repository);
    }
}
