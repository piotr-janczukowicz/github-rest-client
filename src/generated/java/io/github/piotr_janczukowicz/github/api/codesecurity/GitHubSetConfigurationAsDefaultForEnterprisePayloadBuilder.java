package io.github.piotr_janczukowicz.github.api.codesecurity;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSetConfigurationAsDefaultForEnterprisePayloadBuilder {

    private GitHubDefaultForNewRepos defaultForNewRepos;

    private GitHubSetConfigurationAsDefaultForEnterprisePayloadBuilder() {}

    public static GitHubSetConfigurationAsDefaultForEnterprisePayloadBuilder builder() {
        return new GitHubSetConfigurationAsDefaultForEnterprisePayloadBuilder();
    }

    public static GitHubSetConfigurationAsDefaultForEnterprisePayloadBuilder builder(final GitHubSetConfigurationAsDefaultForEnterprisePayload from) {
        return new GitHubSetConfigurationAsDefaultForEnterprisePayloadBuilder()
                .defaultForNewRepos(from.defaultForNewRepos());
    }

    public GitHubSetConfigurationAsDefaultForEnterprisePayloadBuilder defaultForNewRepos(final GitHubDefaultForNewRepos defaultForNewRepos) {
        this.defaultForNewRepos = defaultForNewRepos;
        return this;
    }

    public GitHubSetConfigurationAsDefaultForEnterprisePayload build() {
        return new GitHubSetConfigurationAsDefaultForEnterprisePayload(defaultForNewRepos);
    }
}
