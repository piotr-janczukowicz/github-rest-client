package io.github.piotr_janczukowicz.github.api.agentautomations;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public enum GitHubAutomationPullRequestCommentCommentTypeInput {
    TIMELINE_COMMENT("timeline_comment"),
    REVIEW_COMMENT("review_comment");

    private static final EnumUtils.ValueIndex<GitHubAutomationPullRequestCommentCommentTypeInput> VALUE_INDEX =
            EnumUtils.index(
                    GitHubAutomationPullRequestCommentCommentTypeInput.class,
                    GitHubAutomationPullRequestCommentCommentTypeInput::value);

    private final String value;

    GitHubAutomationPullRequestCommentCommentTypeInput(final String value) {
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
    public static GitHubAutomationPullRequestCommentCommentTypeInput of(final String value) {
        return VALUE_INDEX.require(value, "automation pull request comment comment type input");
    }
}
