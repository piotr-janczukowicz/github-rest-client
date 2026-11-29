package io.github.piotr_janczukowicz.github.api.issues;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public enum GitHubIssueSuggestionAction {
    SET_TYPE("set_type"),
    ADD_LABEL("add_label"),
    ADD_FIELD("add_field"),
    ADD_ASSIGNEE("add_assignee"),
    CLOSE_ISSUE("close_issue"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubIssueSuggestionAction> VALUE_INDEX =
            EnumUtils.index(GitHubIssueSuggestionAction.class, GitHubIssueSuggestionAction::value);

    private final String value;

    GitHubIssueSuggestionAction(final String value) {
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
    public static GitHubIssueSuggestionAction of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
