package io.github.piotr_janczukowicz.github.api.codesecurity;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSetConfigurationAsDefaultResponseBuilder {

    private GitHubDefaultForNewRepos defaultForNewRepos;
    private GitHubCodeSecurityConfiguration configuration;

    private GitHubSetConfigurationAsDefaultResponseBuilder() {}

    public static GitHubSetConfigurationAsDefaultResponseBuilder builder() {
        return new GitHubSetConfigurationAsDefaultResponseBuilder();
    }

    public static GitHubSetConfigurationAsDefaultResponseBuilder builder(final GitHubSetConfigurationAsDefaultResponse from) {
        return new GitHubSetConfigurationAsDefaultResponseBuilder()
                .defaultForNewRepos(from.defaultForNewRepos())
                .configuration(from.configuration());
    }

    public GitHubSetConfigurationAsDefaultResponseBuilder defaultForNewRepos(final GitHubDefaultForNewRepos defaultForNewRepos) {
        this.defaultForNewRepos = defaultForNewRepos;
        return this;
    }

    public GitHubSetConfigurationAsDefaultResponseBuilder configuration(final GitHubCodeSecurityConfiguration configuration) {
        this.configuration = configuration;
        return this;
    }

    public GitHubSetConfigurationAsDefaultResponse build() {
        return new GitHubSetConfigurationAsDefaultResponse(defaultForNewRepos, configuration);
    }
}
