package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubRepositoryRulesetBypassMode {
    ALWAYS("always"),
    PULL_REQUEST("pull_request"),
    EXEMPT("exempt"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubRepositoryRulesetBypassMode> VALUE_INDEX =
            EnumUtils.index(GitHubRepositoryRulesetBypassMode.class, GitHubRepositoryRulesetBypassMode::value);

    private final String value;

    GitHubRepositoryRulesetBypassMode(final String value) {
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
    public static GitHubRepositoryRulesetBypassMode of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
