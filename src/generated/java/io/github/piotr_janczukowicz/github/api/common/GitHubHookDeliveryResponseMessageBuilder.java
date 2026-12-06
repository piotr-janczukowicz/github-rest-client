package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitHubHookDeliveryResponseMessageBuilder {

    private Map<String, Object> headers;
    private String payload;

    private GitHubHookDeliveryResponseMessageBuilder() {}

    public static GitHubHookDeliveryResponseMessageBuilder builder() {
        return new GitHubHookDeliveryResponseMessageBuilder();
    }

    public static GitHubHookDeliveryResponseMessageBuilder builder(final GitHubHookDeliveryResponseMessage from) {
        return new GitHubHookDeliveryResponseMessageBuilder()
                .headers(from.headers())
                .payload(from.payload());
    }

    public GitHubHookDeliveryResponseMessageBuilder headers(final Map<String, Object> headers) {
        this.headers = headers;
        return this;
    }

    public GitHubHookDeliveryResponseMessageBuilder payload(final String payload) {
        this.payload = payload;
        return this;
    }

    public GitHubHookDeliveryResponseMessage build() {
        return new GitHubHookDeliveryResponseMessage(headers, payload);
    }
}
