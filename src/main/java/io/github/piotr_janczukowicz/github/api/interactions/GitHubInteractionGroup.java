package io.github.piotr_janczukowicz.github.api.interactions;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public enum GitHubInteractionGroup {
    EXISTING_USERS("existing_users"),
    CONTRIBUTORS_ONLY("contributors_only"),
    COLLABORATORS_ONLY("collaborators_only"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubInteractionGroup> VALUE_INDEX =
            EnumUtils.index(GitHubInteractionGroup.class, GitHubInteractionGroup::value);

    private final String value;

    GitHubInteractionGroup(final String value) {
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
    public static GitHubInteractionGroup of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
