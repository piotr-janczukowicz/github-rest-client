package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubWebhookConfig;
import java.util.List;

@Generated
public final class GitHubUpdateWebhookPayloadBuilder {

    private GitHubWebhookConfig config;
    private List<String> events;
    private List<String> addEvents;
    private List<String> removeEvents;
    private Boolean active;

    private GitHubUpdateWebhookPayloadBuilder() {}

    public static GitHubUpdateWebhookPayloadBuilder builder() {
        return new GitHubUpdateWebhookPayloadBuilder();
    }

    public static GitHubUpdateWebhookPayloadBuilder builder(final GitHubUpdateWebhookPayload from) {
        return new GitHubUpdateWebhookPayloadBuilder()
                .config(from.config())
                .events(from.events())
                .addEvents(from.addEvents())
                .removeEvents(from.removeEvents())
                .active(from.active());
    }

    public GitHubUpdateWebhookPayloadBuilder config(final GitHubWebhookConfig config) {
        this.config = config;
        return this;
    }

    public GitHubUpdateWebhookPayloadBuilder events(final List<String> events) {
        this.events = events;
        return this;
    }

    public GitHubUpdateWebhookPayloadBuilder addEvents(final List<String> addEvents) {
        this.addEvents = addEvents;
        return this;
    }

    public GitHubUpdateWebhookPayloadBuilder removeEvents(final List<String> removeEvents) {
        this.removeEvents = removeEvents;
        return this;
    }

    public GitHubUpdateWebhookPayloadBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitHubUpdateWebhookPayload build() {
        return new GitHubUpdateWebhookPayload(config, events, addEvents, removeEvents, active);
    }
}
