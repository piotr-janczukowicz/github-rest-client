package io.github.piotr_janczukowicz.github.api.pullrequests;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public enum GitHubGetAgentMergeEnrollmentResponseAllowedAction {
    FIX_CI("fix_ci"),
    RESOLVE_MERGE_CONFLICTS("resolve_merge_conflicts"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubGetAgentMergeEnrollmentResponseAllowedAction> VALUE_INDEX =
            EnumUtils.index(
                    GitHubGetAgentMergeEnrollmentResponseAllowedAction.class,
                    GitHubGetAgentMergeEnrollmentResponseAllowedAction::value);

    private final String value;

    GitHubGetAgentMergeEnrollmentResponseAllowedAction(final String value) {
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
    public static GitHubGetAgentMergeEnrollmentResponseAllowedAction of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
