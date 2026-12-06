package io.github.piotr_janczukowicz.github.api.codesecurity;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSetConfigurationAsDefaultForEnterpriseResponseBuilder {

    private GitHubDefaultForNewRepos defaultForNewRepos;
    private GitHubCodeSecurityConfiguration configuration;

    private GitHubSetConfigurationAsDefaultForEnterpriseResponseBuilder() {}

    public static GitHubSetConfigurationAsDefaultForEnterpriseResponseBuilder builder() {
        return new GitHubSetConfigurationAsDefaultForEnterpriseResponseBuilder();
    }

    public static GitHubSetConfigurationAsDefaultForEnterpriseResponseBuilder builder(final GitHubSetConfigurationAsDefaultForEnterpriseResponse from) {
        return new GitHubSetConfigurationAsDefaultForEnterpriseResponseBuilder()
                .defaultForNewRepos(from.defaultForNewRepos())
                .configuration(from.configuration());
    }

    public GitHubSetConfigurationAsDefaultForEnterpriseResponseBuilder defaultForNewRepos(final GitHubDefaultForNewRepos defaultForNewRepos) {
        this.defaultForNewRepos = defaultForNewRepos;
        return this;
    }

    public GitHubSetConfigurationAsDefaultForEnterpriseResponseBuilder configuration(final GitHubCodeSecurityConfiguration configuration) {
        this.configuration = configuration;
        return this;
    }

    public GitHubSetConfigurationAsDefaultForEnterpriseResponse build() {
        return new GitHubSetConfigurationAsDefaultForEnterpriseResponse(defaultForNewRepos, configuration);
    }
}
