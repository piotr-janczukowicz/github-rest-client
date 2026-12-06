package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubCredentialAuthorizationBuilder {

    private String login;
    private long credentialId;
    private GitHubCredentialAuthorizationCredentialType credentialType;
    private String tokenLastEight;
    private Instant credentialAuthorizedAt;
    private List<String> scopes;
    private String fingerprint;
    private Instant credentialAccessedAt;
    private Long authorizedCredentialId;
    private String authorizedCredentialTitle;
    private String authorizedCredentialNote;
    private Instant authorizedCredentialExpiresAt;

    private GitHubCredentialAuthorizationBuilder() {}

    public static GitHubCredentialAuthorizationBuilder builder() {
        return new GitHubCredentialAuthorizationBuilder();
    }

    public static GitHubCredentialAuthorizationBuilder builder(final GitHubCredentialAuthorization from) {
        return new GitHubCredentialAuthorizationBuilder()
                .login(from.login())
                .credentialId(from.credentialId())
                .credentialType(from.credentialType())
                .tokenLastEight(from.tokenLastEight())
                .credentialAuthorizedAt(from.credentialAuthorizedAt())
                .scopes(from.scopes())
                .fingerprint(from.fingerprint())
                .credentialAccessedAt(from.credentialAccessedAt())
                .authorizedCredentialId(from.authorizedCredentialId())
                .authorizedCredentialTitle(from.authorizedCredentialTitle())
                .authorizedCredentialNote(from.authorizedCredentialNote())
                .authorizedCredentialExpiresAt(from.authorizedCredentialExpiresAt());
    }

    public GitHubCredentialAuthorizationBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubCredentialAuthorizationBuilder credentialId(final long credentialId) {
        this.credentialId = credentialId;
        return this;
    }

    public GitHubCredentialAuthorizationBuilder credentialType(final GitHubCredentialAuthorizationCredentialType credentialType) {
        this.credentialType = credentialType;
        return this;
    }

    public GitHubCredentialAuthorizationBuilder tokenLastEight(final String tokenLastEight) {
        this.tokenLastEight = tokenLastEight;
        return this;
    }

    public GitHubCredentialAuthorizationBuilder credentialAuthorizedAt(final Instant credentialAuthorizedAt) {
        this.credentialAuthorizedAt = credentialAuthorizedAt;
        return this;
    }

    public GitHubCredentialAuthorizationBuilder scopes(final List<String> scopes) {
        this.scopes = scopes;
        return this;
    }

    public GitHubCredentialAuthorizationBuilder fingerprint(final String fingerprint) {
        this.fingerprint = fingerprint;
        return this;
    }

    public GitHubCredentialAuthorizationBuilder credentialAccessedAt(final Instant credentialAccessedAt) {
        this.credentialAccessedAt = credentialAccessedAt;
        return this;
    }

    public GitHubCredentialAuthorizationBuilder authorizedCredentialId(final Long authorizedCredentialId) {
        this.authorizedCredentialId = authorizedCredentialId;
        return this;
    }

    public GitHubCredentialAuthorizationBuilder authorizedCredentialTitle(final String authorizedCredentialTitle) {
        this.authorizedCredentialTitle = authorizedCredentialTitle;
        return this;
    }

    public GitHubCredentialAuthorizationBuilder authorizedCredentialNote(final String authorizedCredentialNote) {
        this.authorizedCredentialNote = authorizedCredentialNote;
        return this;
    }

    public GitHubCredentialAuthorizationBuilder authorizedCredentialExpiresAt(final Instant authorizedCredentialExpiresAt) {
        this.authorizedCredentialExpiresAt = authorizedCredentialExpiresAt;
        return this;
    }

    public GitHubCredentialAuthorization build() {
        return new GitHubCredentialAuthorization(login, credentialId, credentialType, tokenLastEight, credentialAuthorizedAt, scopes, fingerprint, credentialAccessedAt, authorizedCredentialId, authorizedCredentialTitle, authorizedCredentialNote, authorizedCredentialExpiresAt);
    }
}
