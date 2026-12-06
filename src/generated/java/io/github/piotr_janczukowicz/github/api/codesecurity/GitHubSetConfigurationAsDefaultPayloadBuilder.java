package io.github.piotr_janczukowicz.github.api.codesecurity;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSetConfigurationAsDefaultPayloadBuilder {

    private GitHubDefaultForNewRepos defaultForNewRepos;

    private GitHubSetConfigurationAsDefaultPayloadBuilder() {}

    public static GitHubSetConfigurationAsDefaultPayloadBuilder builder() {
        return new GitHubSetConfigurationAsDefaultPayloadBuilder();
    }

    public static GitHubSetConfigurationAsDefaultPayloadBuilder builder(final GitHubSetConfigurationAsDefaultPayload from) {
        return new GitHubSetConfigurationAsDefaultPayloadBuilder()
                .defaultForNewRepos(from.defaultForNewRepos());
    }

    public GitHubSetConfigurationAsDefaultPayloadBuilder defaultForNewRepos(final GitHubDefaultForNewRepos defaultForNewRepos) {
        this.defaultForNewRepos = defaultForNewRepos;
        return this;
    }

    public GitHubSetConfigurationAsDefaultPayload build() {
        return new GitHubSetConfigurationAsDefaultPayload(defaultForNewRepos);
    }
}
