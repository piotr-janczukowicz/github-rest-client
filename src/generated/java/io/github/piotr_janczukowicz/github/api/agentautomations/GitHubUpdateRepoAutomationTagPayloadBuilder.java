package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateRepoAutomationTagPayloadBuilder {

    private String name;
    private String description;
    private String expectedTagVersion;

    private GitHubUpdateRepoAutomationTagPayloadBuilder() {}

    public static GitHubUpdateRepoAutomationTagPayloadBuilder builder() {
        return new GitHubUpdateRepoAutomationTagPayloadBuilder();
    }

    public static GitHubUpdateRepoAutomationTagPayloadBuilder builder(final GitHubUpdateRepoAutomationTagPayload from) {
        return new GitHubUpdateRepoAutomationTagPayloadBuilder()
                .name(from.name())
                .description(from.description())
                .expectedTagVersion(from.expectedTagVersion());
    }

    public GitHubUpdateRepoAutomationTagPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateRepoAutomationTagPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubUpdateRepoAutomationTagPayloadBuilder expectedTagVersion(final String expectedTagVersion) {
        this.expectedTagVersion = expectedTagVersion;
        return this;
    }

    public GitHubUpdateRepoAutomationTagPayload build() {
        return new GitHubUpdateRepoAutomationTagPayload(name, description, expectedTagVersion);
    }
}
