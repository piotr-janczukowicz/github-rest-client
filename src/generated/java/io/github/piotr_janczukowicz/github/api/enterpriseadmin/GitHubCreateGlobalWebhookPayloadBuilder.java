package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCreateGlobalWebhookPayloadBuilder {

    private String name;
    private GitHubCreateGlobalWebhookPayloadConfig config;
    private List<String> events;
    private Boolean active;

    private GitHubCreateGlobalWebhookPayloadBuilder() {}

    public static GitHubCreateGlobalWebhookPayloadBuilder builder() {
        return new GitHubCreateGlobalWebhookPayloadBuilder();
    }

    public static GitHubCreateGlobalWebhookPayloadBuilder builder(final GitHubCreateGlobalWebhookPayload from) {
        return new GitHubCreateGlobalWebhookPayloadBuilder()
                .name(from.name())
                .config(from.config())
                .events(from.events())
                .active(from.active());
    }

    public GitHubCreateGlobalWebhookPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateGlobalWebhookPayloadBuilder config(final GitHubCreateGlobalWebhookPayloadConfig config) {
        this.config = config;
        return this;
    }

    public GitHubCreateGlobalWebhookPayloadBuilder events(final List<String> events) {
        this.events = events;
        return this;
    }

    public GitHubCreateGlobalWebhookPayloadBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitHubCreateGlobalWebhookPayload build() {
        return new GitHubCreateGlobalWebhookPayload(name, config, events, active);
    }
}
