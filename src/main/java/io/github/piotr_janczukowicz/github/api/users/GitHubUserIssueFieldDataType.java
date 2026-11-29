package io.github.piotr_janczukowicz.github.api.users;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public enum GitHubUserIssueFieldDataType {
    TEXT("text"),
    DATE("date"),
    SINGLE_SELECT("single_select"),
    MULTI_SELECT("multi_select"),
    NUMBER("number"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubUserIssueFieldDataType> VALUE_INDEX =
            EnumUtils.index(GitHubUserIssueFieldDataType.class, GitHubUserIssueFieldDataType::value);

    private final String value;

    GitHubUserIssueFieldDataType(final String value) {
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
    public static GitHubUserIssueFieldDataType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
