package io.github.piotr_janczukowicz.github.api.pages;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubPagesSourcePath {
    ROOT("/"),
    DOCS("/docs");

    private static final EnumUtils.ValueIndex<GitHubPagesSourcePath> VALUE_INDEX =
            EnumUtils.index(GitHubPagesSourcePath.class, GitHubPagesSourcePath::value);

    private final String value;

    GitHubPagesSourcePath(final String value) {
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
    public static GitHubPagesSourcePath of(final String value) {
        return VALUE_INDEX.require(value, "pages source path");
    }
}
