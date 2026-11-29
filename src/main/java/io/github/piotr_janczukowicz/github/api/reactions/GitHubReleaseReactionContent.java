package io.github.piotr_janczukowicz.github.api.reactions;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubReleaseReactionContent {
    PLUS_ONE("+1"),
    LAUGH("laugh"),
    HEART("heart"),
    HOORAY("hooray"),
    ROCKET("rocket"),
    EYES("eyes");

    private static final EnumUtils.ValueIndex<GitHubReleaseReactionContent> VALUE_INDEX =
            EnumUtils.index(GitHubReleaseReactionContent.class, GitHubReleaseReactionContent::value);

    private final String value;

    GitHubReleaseReactionContent(final String value) {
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
    public static GitHubReleaseReactionContent of(final String value) {
        return VALUE_INDEX.require(value, "release reaction content");
    }
}
