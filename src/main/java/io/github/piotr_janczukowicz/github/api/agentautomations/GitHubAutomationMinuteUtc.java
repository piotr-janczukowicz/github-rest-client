package io.github.piotr_janczukowicz.github.api.agentautomations;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;
import org.jspecify.annotations.Nullable;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public enum GitHubAutomationMinuteUtc {
    ZERO(0),
    FIFTEEN(15),
    THIRTY(30),
    FORTY_FIVE(45),
    UNRECOGNIZED(null);

    private static final EnumUtils.ValueIndex<GitHubAutomationMinuteUtc> VALUE_INDEX =
            EnumUtils.index(GitHubAutomationMinuteUtc.class, constant -> String.valueOf(constant.value));

    @JsonValue
    private final @Nullable Integer value;

    GitHubAutomationMinuteUtc(final @Nullable Integer value) {
        this.value = value;
    }

    /**
     * Returns the value sent and expected in JSON.
     *
     * @return the value
     * @throws IllegalStateException if this is {@link #UNRECOGNIZED}
     */
    public int value() {
        if (this == UNRECOGNIZED) {
            throw new IllegalStateException("UNRECOGNIZED has no value");
        }
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     */
    @JsonCreator
    public static GitHubAutomationMinuteUtc of(final int value) {
        return VALUE_INDEX.of(String.valueOf(value), UNRECOGNIZED);
    }
}
