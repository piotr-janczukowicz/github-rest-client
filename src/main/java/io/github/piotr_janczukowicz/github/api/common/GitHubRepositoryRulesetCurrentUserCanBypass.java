package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubRepositoryRulesetCurrentUserCanBypass {
    ALWAYS("always"),
    PULL_REQUESTS_ONLY("pull_requests_only"),
    NEVER("never"),
    EXEMPT("exempt"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubRepositoryRulesetCurrentUserCanBypass> VALUE_INDEX =
            EnumUtils.index(
                    GitHubRepositoryRulesetCurrentUserCanBypass.class,
                    GitHubRepositoryRulesetCurrentUserCanBypass::value);

    private final String value;

    GitHubRepositoryRulesetCurrentUserCanBypass(final String value) {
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
    public static GitHubRepositoryRulesetCurrentUserCanBypass of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
