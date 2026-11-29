package io.github.piotr_janczukowicz.github.api.gitdatabase;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubCreateTreeEntryMode {
    FILE("100644"),
    EXECUTABLE("100755"),
    SUBDIRECTORY("040000"),
    SUBMODULE("160000"),
    SYMLINK("120000");

    private static final EnumUtils.ValueIndex<GitHubCreateTreeEntryMode> VALUE_INDEX =
            EnumUtils.index(GitHubCreateTreeEntryMode.class, GitHubCreateTreeEntryMode::value);

    private final String value;

    GitHubCreateTreeEntryMode(final String value) {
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
    public static GitHubCreateTreeEntryMode of(final String value) {
        return VALUE_INDEX.require(value, "create tree entry mode");
    }
}
