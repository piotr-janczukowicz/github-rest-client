package io.github.piotr_janczukowicz.github.api.codesecurity;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubCodeSecurityAttachmentStatus {
    ATTACHED("attached"),
    ATTACHING("attaching"),
    DETACHED("detached"),
    REMOVED("removed"),
    ENFORCED("enforced"),
    FAILED("failed"),
    UPDATING("updating"),
    REMOVED_BY_ENTERPRISE("removed_by_enterprise"),
    ENTERPRISE_ENFORCED("enterprise_enforced"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubCodeSecurityAttachmentStatus> VALUE_INDEX =
            EnumUtils.index(GitHubCodeSecurityAttachmentStatus.class, GitHubCodeSecurityAttachmentStatus::value);

    private final String value;

    GitHubCodeSecurityAttachmentStatus(final String value) {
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
    public static GitHubCodeSecurityAttachmentStatus of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
