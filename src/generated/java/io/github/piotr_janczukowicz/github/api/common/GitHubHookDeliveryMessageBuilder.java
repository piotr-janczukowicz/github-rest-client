package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitHubHookDeliveryMessageBuilder {

    private Map<String, Object> headers;
    private Map<String, Object> payload;

    private GitHubHookDeliveryMessageBuilder() {}

    public static GitHubHookDeliveryMessageBuilder builder() {
        return new GitHubHookDeliveryMessageBuilder();
    }

    public static GitHubHookDeliveryMessageBuilder builder(final GitHubHookDeliveryMessage from) {
        return new GitHubHookDeliveryMessageBuilder()
                .headers(from.headers())
                .payload(from.payload());
    }

    public GitHubHookDeliveryMessageBuilder headers(final Map<String, Object> headers) {
        this.headers = headers;
        return this;
    }

    public GitHubHookDeliveryMessageBuilder payload(final Map<String, Object> payload) {
        this.payload = payload;
        return this;
    }

    public GitHubHookDeliveryMessage build() {
        return new GitHubHookDeliveryMessage(headers, payload);
    }
}
