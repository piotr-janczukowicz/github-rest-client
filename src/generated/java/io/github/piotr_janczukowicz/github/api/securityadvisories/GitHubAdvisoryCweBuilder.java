package io.github.piotr_janczukowicz.github.api.securityadvisories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAdvisoryCweBuilder {

    private String cweId;
    private String name;

    private GitHubAdvisoryCweBuilder() {}

    public static GitHubAdvisoryCweBuilder builder() {
        return new GitHubAdvisoryCweBuilder();
    }

    public static GitHubAdvisoryCweBuilder builder(final GitHubAdvisoryCwe from) {
        return new GitHubAdvisoryCweBuilder()
                .cweId(from.cweId())
                .name(from.name());
    }

    public GitHubAdvisoryCweBuilder cweId(final String cweId) {
        this.cweId = cweId;
        return this;
    }

    public GitHubAdvisoryCweBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubAdvisoryCwe build() {
        return new GitHubAdvisoryCwe(cweId, name);
    }
}
