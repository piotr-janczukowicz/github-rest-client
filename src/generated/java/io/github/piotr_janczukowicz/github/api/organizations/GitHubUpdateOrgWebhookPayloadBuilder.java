package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateOrgWebhookPayloadBuilder {

    private GitHubUpdateOrgWebhookConfig config;
    private List<String> events;
    private Boolean active;
    private String name;

    private GitHubUpdateOrgWebhookPayloadBuilder() {}

    public static GitHubUpdateOrgWebhookPayloadBuilder builder() {
        return new GitHubUpdateOrgWebhookPayloadBuilder();
    }

    public static GitHubUpdateOrgWebhookPayloadBuilder builder(final GitHubUpdateOrgWebhookPayload from) {
        return new GitHubUpdateOrgWebhookPayloadBuilder()
                .config(from.config())
                .events(from.events())
                .active(from.active())
                .name(from.name());
    }

    public GitHubUpdateOrgWebhookPayloadBuilder config(final GitHubUpdateOrgWebhookConfig config) {
        this.config = config;
        return this;
    }

    public GitHubUpdateOrgWebhookPayloadBuilder events(final List<String> events) {
        this.events = events;
        return this;
    }

    public GitHubUpdateOrgWebhookPayloadBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitHubUpdateOrgWebhookPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateOrgWebhookPayload build() {
        return new GitHubUpdateOrgWebhookPayload(config, events, active, name);
    }
}
