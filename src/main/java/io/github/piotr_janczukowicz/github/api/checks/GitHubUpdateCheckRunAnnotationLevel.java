package io.github.piotr_janczukowicz.github.api.checks;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubUpdateCheckRunAnnotationLevel {
    NOTICE("notice"),
    WARNING("warning"),
    FAILURE("failure");

    private static final EnumUtils.ValueIndex<GitHubUpdateCheckRunAnnotationLevel> VALUE_INDEX =
            EnumUtils.index(GitHubUpdateCheckRunAnnotationLevel.class, GitHubUpdateCheckRunAnnotationLevel::value);

    private final String value;

    GitHubUpdateCheckRunAnnotationLevel(final String value) {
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
     * @return the matching constant
     * @throws NullPointerException if {@code value} is {@code null}
     * @throws IllegalArgumentException if no constant has {@code value}
     */
    @JsonCreator
    public static GitHubUpdateCheckRunAnnotationLevel of(final String value) {
        return VALUE_INDEX.require(value, "update check run annotation level");
    }
}
