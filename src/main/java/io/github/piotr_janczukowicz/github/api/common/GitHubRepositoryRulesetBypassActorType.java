package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubRepositoryRulesetBypassActorType {
    INTEGRATION("Integration"),
    ORGANIZATION_ADMIN("OrganizationAdmin"),
    REPOSITORY_ROLE("RepositoryRole"),
    TEAM("Team"),
    DEPLOY_KEY("DeployKey"),
    USER("User"),
    ENTERPRISE_OWNER("EnterpriseOwner"),
    ENTERPRISE_ROLE("EnterpriseRole"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubRepositoryRulesetBypassActorType> VALUE_INDEX = EnumUtils.index(
            GitHubRepositoryRulesetBypassActorType.class, GitHubRepositoryRulesetBypassActorType::value);

    private final String value;

    GitHubRepositoryRulesetBypassActorType(final String value) {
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
    public static GitHubRepositoryRulesetBypassActorType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
