package io.github.piotr_janczukowicz.github.api.search;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubIssueSearchResultsLexicalFallbackReason {
    NO_TEXT_TERMS("no_text_terms"),
    QUOTED_TEXT("quoted_text"),
    NON_ISSUE_TARGET("non_issue_target"),
    OR_BOOLEAN_NOT_SUPPORTED("or_boolean_not_supported"),
    NO_ACCESSIBLE_REPOS("no_accessible_repos"),
    SERVER_ERROR("server_error"),
    ONLY_NON_SEMANTIC_FIELDS_REQUESTED("only_non_semantic_fields_requested"),
    SERVICE_UNAVAILABLE("service_unavailable"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubIssueSearchResultsLexicalFallbackReason> VALUE_INDEX =
            EnumUtils.index(
                    GitHubIssueSearchResultsLexicalFallbackReason.class,
                    GitHubIssueSearchResultsLexicalFallbackReason::value);

    private final String value;

    GitHubIssueSearchResultsLexicalFallbackReason(final String value) {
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
    public static GitHubIssueSearchResultsLexicalFallbackReason of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
