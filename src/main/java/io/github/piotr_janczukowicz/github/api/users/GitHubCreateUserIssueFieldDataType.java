package io.github.piotr_janczukowicz.github.api.users;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public enum GitHubCreateUserIssueFieldDataType {
    TEXT("text"),
    DATE("date"),
    SINGLE_SELECT("single_select"),
    MULTI_SELECT("multi_select"),
    NUMBER("number");

    private static final EnumUtils.ValueIndex<GitHubCreateUserIssueFieldDataType> VALUE_INDEX =
            EnumUtils.index(GitHubCreateUserIssueFieldDataType.class, GitHubCreateUserIssueFieldDataType::value);

    private final String value;

    GitHubCreateUserIssueFieldDataType(final String value) {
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
    public static GitHubCreateUserIssueFieldDataType of(final String value) {
        return VALUE_INDEX.require(value, "create user issue field data type");
    }
}
