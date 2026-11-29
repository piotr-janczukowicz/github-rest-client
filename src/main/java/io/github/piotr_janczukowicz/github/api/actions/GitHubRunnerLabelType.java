package io.github.piotr_janczukowicz.github.api.actions;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubRunnerLabelType {
    READ_ONLY("read-only"),
    CUSTOM("custom"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubRunnerLabelType> VALUE_INDEX =
            EnumUtils.index(GitHubRunnerLabelType.class, GitHubRunnerLabelType::value);

    private final String value;

    GitHubRunnerLabelType(final String value) {
        this.value = value;
    }

    @JsonValue
    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    @JsonCreator
    public static GitHubRunnerLabelType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
