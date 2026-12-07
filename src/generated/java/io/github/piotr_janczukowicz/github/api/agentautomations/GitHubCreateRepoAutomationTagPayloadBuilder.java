package io.github.piotr_janczukowicz.github.api.agentautomations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateRepoAutomationTagPayloadBuilder {

    private String name;
    private String description;
    private String idempotencyKey;

    private GitHubCreateRepoAutomationTagPayloadBuilder() {}

    public static GitHubCreateRepoAutomationTagPayloadBuilder builder() {
        return new GitHubCreateRepoAutomationTagPayloadBuilder();
    }

    public static GitHubCreateRepoAutomationTagPayloadBuilder builder(final GitHubCreateRepoAutomationTagPayload from) {
        return new GitHubCreateRepoAutomationTagPayloadBuilder()
                .name(from.name())
                .description(from.description())
                .idempotencyKey(from.idempotencyKey());
    }

    public GitHubCreateRepoAutomationTagPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateRepoAutomationTagPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubCreateRepoAutomationTagPayloadBuilder idempotencyKey(final String idempotencyKey) {
        this.idempotencyKey = idempotencyKey;
        return this;
    }

    public GitHubCreateRepoAutomationTagPayload build() {
        return new GitHubCreateRepoAutomationTagPayload(name, description, idempotencyKey);
    }
}
