package io.github.piotr_janczukowicz.github.api.codesecurity;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubAttachEnterpriseConfigurationScope {
    ALL("all"),
    ALL_WITHOUT_CONFIGURATIONS("all_without_configurations");

    private static final EnumUtils.ValueIndex<GitHubAttachEnterpriseConfigurationScope> VALUE_INDEX = EnumUtils.index(
            GitHubAttachEnterpriseConfigurationScope.class, GitHubAttachEnterpriseConfigurationScope::value);

    private final String value;

    GitHubAttachEnterpriseConfigurationScope(final String value) {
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
    public static GitHubAttachEnterpriseConfigurationScope of(final String value) {
        return VALUE_INDEX.require(value, "attach enterprise configuration scope");
    }
}
