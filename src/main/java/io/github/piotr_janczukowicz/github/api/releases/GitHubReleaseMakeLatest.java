package io.github.piotr_janczukowicz.github.api.releases;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubReleaseMakeLatest {
    TRUE("true"),
    FALSE("false"),
    LEGACY("legacy");

    private static final EnumUtils.ValueIndex<GitHubReleaseMakeLatest> VALUE_INDEX =
            EnumUtils.index(GitHubReleaseMakeLatest.class, GitHubReleaseMakeLatest::value);

    private final String value;

    GitHubReleaseMakeLatest(final String value) {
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
    public static GitHubReleaseMakeLatest of(final String value) {
        return VALUE_INDEX.require(value, "release make latest");
    }
}
