package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitHubCreateDispatchEventPayloadBuilder {

    private String eventType;
    private Map<String, Object> clientPayload;

    private GitHubCreateDispatchEventPayloadBuilder() {}

    public static GitHubCreateDispatchEventPayloadBuilder builder() {
        return new GitHubCreateDispatchEventPayloadBuilder();
    }

    public static GitHubCreateDispatchEventPayloadBuilder builder(final GitHubCreateDispatchEventPayload from) {
        return new GitHubCreateDispatchEventPayloadBuilder()
                .eventType(from.eventType())
                .clientPayload(from.clientPayload());
    }

    public GitHubCreateDispatchEventPayloadBuilder eventType(final String eventType) {
        this.eventType = eventType;
        return this;
    }

    public GitHubCreateDispatchEventPayloadBuilder clientPayload(final Map<String, Object> clientPayload) {
        this.clientPayload = clientPayload;
        return this;
    }

    public GitHubCreateDispatchEventPayload build() {
        return new GitHubCreateDispatchEventPayload(eventType, clientPayload);
    }
}
