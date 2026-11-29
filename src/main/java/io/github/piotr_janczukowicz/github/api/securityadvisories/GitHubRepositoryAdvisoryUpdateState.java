package io.github.piotr_janczukowicz.github.api.securityadvisories;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public enum GitHubRepositoryAdvisoryUpdateState {
    PUBLISHED("published"),
    CLOSED("closed"),
    DRAFT("draft");

    private static final EnumUtils.ValueIndex<GitHubRepositoryAdvisoryUpdateState> VALUE_INDEX =
            EnumUtils.index(GitHubRepositoryAdvisoryUpdateState.class, GitHubRepositoryAdvisoryUpdateState::value);

    private final String value;

    GitHubRepositoryAdvisoryUpdateState(final String value) {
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
    public static GitHubRepositoryAdvisoryUpdateState of(final String value) {
        return VALUE_INDEX.require(value, "repository advisory update state");
    }
}
