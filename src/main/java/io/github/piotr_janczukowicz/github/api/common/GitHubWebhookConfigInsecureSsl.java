package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;
import java.math.BigDecimal;

@ValueUnion(
        string = GitHubWebhookConfigInsecureSsl.Text.class,
        number = GitHubWebhookConfigInsecureSsl.DecimalValue.class,
        unknown = GitHubWebhookConfigInsecureSslUnknown.class)
public sealed interface GitHubWebhookConfigInsecureSsl
        permits GitHubWebhookConfigInsecureSsl.Text,
                GitHubWebhookConfigInsecureSsl.DecimalValue,
                GitHubWebhookConfigInsecureSslUnknown {

    static GitHubWebhookConfigInsecureSsl of(final String value) {
        return new Text(value);
    }

    static GitHubWebhookConfigInsecureSsl of(final BigDecimal value) {
        return new DecimalValue(value);
    }

    static GitHubWebhookConfigInsecureSsl of(final long value) {
        return new DecimalValue(BigDecimal.valueOf(value));
    }

    record Text(@JsonValue String value) implements GitHubWebhookConfigInsecureSsl {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }

    record DecimalValue(@JsonValue BigDecimal value) implements GitHubWebhookConfigInsecureSsl {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public DecimalValue {
            requireNonNull(value, "value");
        }
    }
}
