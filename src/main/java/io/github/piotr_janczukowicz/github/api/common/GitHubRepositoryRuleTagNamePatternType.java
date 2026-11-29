package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubRepositoryRuleTagNamePatternType {
    TAG_NAME_PATTERN("tag_name_pattern"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubRepositoryRuleTagNamePatternType> VALUE_INDEX = EnumUtils.index(
            GitHubRepositoryRuleTagNamePatternType.class, GitHubRepositoryRuleTagNamePatternType::value);

    private final String value;

    GitHubRepositoryRuleTagNamePatternType(final String value) {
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
    public static GitHubRepositoryRuleTagNamePatternType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
