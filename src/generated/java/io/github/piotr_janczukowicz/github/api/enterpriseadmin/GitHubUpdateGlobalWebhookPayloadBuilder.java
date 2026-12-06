package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateGlobalWebhookPayloadBuilder {

    private GitHubUpdateGlobalWebhookPayloadConfig config;
    private List<String> events;
    private Boolean active;

    private GitHubUpdateGlobalWebhookPayloadBuilder() {}

    public static GitHubUpdateGlobalWebhookPayloadBuilder builder() {
        return new GitHubUpdateGlobalWebhookPayloadBuilder();
    }

    public static GitHubUpdateGlobalWebhookPayloadBuilder builder(final GitHubUpdateGlobalWebhookPayload from) {
        return new GitHubUpdateGlobalWebhookPayloadBuilder()
                .config(from.config())
                .events(from.events())
                .active(from.active());
    }

    public GitHubUpdateGlobalWebhookPayloadBuilder config(final GitHubUpdateGlobalWebhookPayloadConfig config) {
        this.config = config;
        return this;
    }

    public GitHubUpdateGlobalWebhookPayloadBuilder events(final List<String> events) {
        this.events = events;
        return this;
    }

    public GitHubUpdateGlobalWebhookPayloadBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitHubUpdateGlobalWebhookPayload build() {
        return new GitHubUpdateGlobalWebhookPayload(config, events, active);
    }
}
