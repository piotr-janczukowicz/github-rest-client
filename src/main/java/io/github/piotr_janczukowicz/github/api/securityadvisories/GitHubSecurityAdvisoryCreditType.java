package io.github.piotr_janczukowicz.github.api.securityadvisories;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubSecurityAdvisoryCreditType {
    ANALYST("analyst"),
    FINDER("finder"),
    REPORTER("reporter"),
    COORDINATOR("coordinator"),
    REMEDIATION_DEVELOPER("remediation_developer"),
    REMEDIATION_REVIEWER("remediation_reviewer"),
    REMEDIATION_VERIFIER("remediation_verifier"),
    TOOL("tool"),
    SPONSOR("sponsor"),
    OTHER("other"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubSecurityAdvisoryCreditType> VALUE_INDEX =
            EnumUtils.index(GitHubSecurityAdvisoryCreditType.class, GitHubSecurityAdvisoryCreditType::value);

    private final String value;

    GitHubSecurityAdvisoryCreditType(final String value) {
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
    public static GitHubSecurityAdvisoryCreditType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
