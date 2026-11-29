package io.github.piotr_janczukowicz.github.api.search;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubIssueSearchResultsSearchType {
    LEXICAL("lexical"),
    SEMANTIC("semantic"),
    HYBRID("hybrid"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubIssueSearchResultsSearchType> VALUE_INDEX =
            EnumUtils.index(GitHubIssueSearchResultsSearchType.class, GitHubIssueSearchResultsSearchType::value);

    private final String value;

    GitHubIssueSearchResultsSearchType(final String value) {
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
    public static GitHubIssueSearchResultsSearchType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
