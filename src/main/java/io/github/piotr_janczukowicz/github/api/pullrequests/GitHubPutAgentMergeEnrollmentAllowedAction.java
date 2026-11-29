package io.github.piotr_janczukowicz.github.api.pullrequests;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public enum GitHubPutAgentMergeEnrollmentAllowedAction {
    FIX_CI("fix_ci"),
    RESOLVE_MERGE_CONFLICTS("resolve_merge_conflicts");

    private static final EnumUtils.ValueIndex<GitHubPutAgentMergeEnrollmentAllowedAction> VALUE_INDEX = EnumUtils.index(
            GitHubPutAgentMergeEnrollmentAllowedAction.class, GitHubPutAgentMergeEnrollmentAllowedAction::value);

    private final String value;

    GitHubPutAgentMergeEnrollmentAllowedAction(final String value) {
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
    public static GitHubPutAgentMergeEnrollmentAllowedAction of(final String value) {
        return VALUE_INDEX.require(value, "put agent merge enrollment allowed action");
    }
}
