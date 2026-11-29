package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public record GitHubWebhookConfigInsecureSslUnknown(
        @JsonValue Object value) implements GitHubWebhookConfigInsecureSsl {
    @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
    public GitHubWebhookConfigInsecureSslUnknown {
        requireNonNull(value, "value");
    }
}
