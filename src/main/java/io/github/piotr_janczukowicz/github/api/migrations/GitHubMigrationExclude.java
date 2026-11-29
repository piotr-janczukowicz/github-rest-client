package io.github.piotr_janczukowicz.github.api.migrations;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubMigrationExclude {
    REPOSITORIES("repositories");

    private static final EnumUtils.ValueIndex<GitHubMigrationExclude> VALUE_INDEX =
            EnumUtils.index(GitHubMigrationExclude.class, GitHubMigrationExclude::value);

    private final String value;

    GitHubMigrationExclude(final String value) {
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
    public static GitHubMigrationExclude of(final String value) {
        return VALUE_INDEX.require(value, "migration exclude");
    }
}
