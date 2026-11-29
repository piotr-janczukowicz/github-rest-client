package io.github.piotr_janczukowicz.github.api.codesecurity;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubCodeSecurityEnablement {
    ENABLED("enabled"),
    DISABLED("disabled"),
    NOT_SET("not_set"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubCodeSecurityEnablement> VALUE_INDEX =
            EnumUtils.index(GitHubCodeSecurityEnablement.class, GitHubCodeSecurityEnablement::value);

    private final String value;

    GitHubCodeSecurityEnablement(final String value) {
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
    public static GitHubCodeSecurityEnablement of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
