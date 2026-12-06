package io.github.piotr_janczukowicz.github.api.codesecurity;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCodeSecurityDefaultConfigurationBuilder {

    private GitHubDefaultConfigurationForNewRepos defaultForNewRepos;
    private GitHubCodeSecurityConfiguration configuration;

    private GitHubCodeSecurityDefaultConfigurationBuilder() {}

    public static GitHubCodeSecurityDefaultConfigurationBuilder builder() {
        return new GitHubCodeSecurityDefaultConfigurationBuilder();
    }

    public static GitHubCodeSecurityDefaultConfigurationBuilder builder(final GitHubCodeSecurityDefaultConfiguration from) {
        return new GitHubCodeSecurityDefaultConfigurationBuilder()
                .defaultForNewRepos(from.defaultForNewRepos())
                .configuration(from.configuration());
    }

    public GitHubCodeSecurityDefaultConfigurationBuilder defaultForNewRepos(final GitHubDefaultConfigurationForNewRepos defaultForNewRepos) {
        this.defaultForNewRepos = defaultForNewRepos;
        return this;
    }

    public GitHubCodeSecurityDefaultConfigurationBuilder configuration(final GitHubCodeSecurityConfiguration configuration) {
        this.configuration = configuration;
        return this;
    }

    public GitHubCodeSecurityDefaultConfiguration build() {
        return new GitHubCodeSecurityDefaultConfiguration(defaultForNewRepos, configuration);
    }
}
