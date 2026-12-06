package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCreateOrgWebhookPayloadBuilder {

    private String name;
    private GitHubCreateOrgWebhookConfig config;
    private List<String> events;
    private Boolean active;

    private GitHubCreateOrgWebhookPayloadBuilder() {}

    public static GitHubCreateOrgWebhookPayloadBuilder builder() {
        return new GitHubCreateOrgWebhookPayloadBuilder();
    }

    public static GitHubCreateOrgWebhookPayloadBuilder builder(final GitHubCreateOrgWebhookPayload from) {
        return new GitHubCreateOrgWebhookPayloadBuilder()
                .name(from.name())
                .config(from.config())
                .events(from.events())
                .active(from.active());
    }

    public GitHubCreateOrgWebhookPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateOrgWebhookPayloadBuilder config(final GitHubCreateOrgWebhookConfig config) {
        this.config = config;
        return this;
    }

    public GitHubCreateOrgWebhookPayloadBuilder events(final List<String> events) {
        this.events = events;
        return this;
    }

    public GitHubCreateOrgWebhookPayloadBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitHubCreateOrgWebhookPayload build() {
        return new GitHubCreateOrgWebhookPayload(name, config, events, active);
    }
}
