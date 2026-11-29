package io.github.piotr_janczukowicz.github.api.pages;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitHubPagesHttpsCertificateState {
    NEW("new"),
    AUTHORIZATION_CREATED("authorization_created"),
    AUTHORIZATION_PENDING("authorization_pending"),
    AUTHORIZED("authorized"),
    AUTHORIZATION_REVOKED("authorization_revoked"),
    ISSUED("issued"),
    UPLOADED("uploaded"),
    APPROVED("approved"),
    ERRORED("errored"),
    BAD_AUTHZ("bad_authz"),
    DESTROY_PENDING("destroy_pending"),
    DNS_CHANGED("dns_changed"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubPagesHttpsCertificateState> VALUE_INDEX =
            EnumUtils.index(GitHubPagesHttpsCertificateState.class, GitHubPagesHttpsCertificateState::value);

    private final String value;

    GitHubPagesHttpsCertificateState(final String value) {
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
    public static GitHubPagesHttpsCertificateState of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
