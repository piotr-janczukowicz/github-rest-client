package io.github.piotr_janczukowicz.github.api.codequality;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public enum GitHubListFindingsForRepoState {
    OPEN("open"),
    DISMISSED("dismissed");

    private static final EnumUtils.ValueIndex<GitHubListFindingsForRepoState> VALUE_INDEX =
            EnumUtils.index(GitHubListFindingsForRepoState.class, GitHubListFindingsForRepoState::value);

    private final String value;

    GitHubListFindingsForRepoState(final String value) {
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
    public static GitHubListFindingsForRepoState of(final String value) {
        return VALUE_INDEX.require(value, "list findings for repo state");
    }
}
