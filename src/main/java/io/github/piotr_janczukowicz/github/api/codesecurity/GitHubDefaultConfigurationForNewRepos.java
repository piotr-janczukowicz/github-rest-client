package io.github.piotr_janczukowicz.github.api.codesecurity;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubDefaultConfigurationForNewRepos {
    PUBLIC("public"),
    PRIVATE_AND_INTERNAL("private_and_internal"),
    ALL("all"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubDefaultConfigurationForNewRepos> VALUE_INDEX =
            EnumUtils.index(GitHubDefaultConfigurationForNewRepos.class, GitHubDefaultConfigurationForNewRepos::value);

    private final String value;

    GitHubDefaultConfigurationForNewRepos(final String value) {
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
    public static GitHubDefaultConfigurationForNewRepos of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
