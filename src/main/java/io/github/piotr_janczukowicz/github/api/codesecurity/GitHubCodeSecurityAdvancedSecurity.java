package io.github.piotr_janczukowicz.github.api.codesecurity;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubCodeSecurityAdvancedSecurity {
    ENABLED("enabled"),
    DISABLED("disabled"),
    CODE_SECURITY("code_security"),
    SECRET_PROTECTION("secret_protection"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubCodeSecurityAdvancedSecurity> VALUE_INDEX =
            EnumUtils.index(GitHubCodeSecurityAdvancedSecurity.class, GitHubCodeSecurityAdvancedSecurity::value);

    private final String value;

    GitHubCodeSecurityAdvancedSecurity(final String value) {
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
    public static GitHubCodeSecurityAdvancedSecurity of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
