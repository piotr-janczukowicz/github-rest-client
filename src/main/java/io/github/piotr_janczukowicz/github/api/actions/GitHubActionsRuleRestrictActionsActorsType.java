package io.github.piotr_janczukowicz.github.api.actions;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.GhesVersions;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC, GitHubFlavor.GHES})
@GhesVersions(since = "3.23")
public enum GitHubActionsRuleRestrictActionsActorsType {
    RESTRICT_ACTIONS_ACTORS("restrict_actions_actors"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubActionsRuleRestrictActionsActorsType> VALUE_INDEX = EnumUtils.index(
            GitHubActionsRuleRestrictActionsActorsType.class, GitHubActionsRuleRestrictActionsActorsType::value);

    private final String value;

    GitHubActionsRuleRestrictActionsActorsType(final String value) {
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
    public static GitHubActionsRuleRestrictActionsActorsType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
