package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubWebhookConfig;
import java.util.List;

@Generated
public final class GitHubCreateWebhookPayloadBuilder {

    private String name;
    private GitHubWebhookConfig config;
    private List<String> events;
    private Boolean active;

    private GitHubCreateWebhookPayloadBuilder() {}

    public static GitHubCreateWebhookPayloadBuilder builder() {
        return new GitHubCreateWebhookPayloadBuilder();
    }

    public static GitHubCreateWebhookPayloadBuilder builder(final GitHubCreateWebhookPayload from) {
        return new GitHubCreateWebhookPayloadBuilder()
                .name(from.name())
                .config(from.config())
                .events(from.events())
                .active(from.active());
    }

    public GitHubCreateWebhookPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateWebhookPayloadBuilder config(final GitHubWebhookConfig config) {
        this.config = config;
        return this;
    }

    public GitHubCreateWebhookPayloadBuilder events(final List<String> events) {
        this.events = events;
        return this;
    }

    public GitHubCreateWebhookPayloadBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitHubCreateWebhookPayload build() {
        return new GitHubCreateWebhookPayload(name, config, events, active);
    }
}
