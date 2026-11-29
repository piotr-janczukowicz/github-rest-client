package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubRepositoryRuleNonFastForwardType {
    NON_FAST_FORWARD("non_fast_forward"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubRepositoryRuleNonFastForwardType> VALUE_INDEX = EnumUtils.index(
            GitHubRepositoryRuleNonFastForwardType.class, GitHubRepositoryRuleNonFastForwardType::value);

    private final String value;

    GitHubRepositoryRuleNonFastForwardType(final String value) {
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
    public static GitHubRepositoryRuleNonFastForwardType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
