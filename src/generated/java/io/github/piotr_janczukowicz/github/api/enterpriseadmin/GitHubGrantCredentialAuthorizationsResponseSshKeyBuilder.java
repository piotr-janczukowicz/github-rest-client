package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubGrantCredentialAuthorizationsResponseSshKeyBuilder {

    private long credentialId;
    private GitHubGrantCredentialAuthorizationsCredentialType credentialType;
    private String fingerprint;
    private List<String> organizations;

    private GitHubGrantCredentialAuthorizationsResponseSshKeyBuilder() {}

    public static GitHubGrantCredentialAuthorizationsResponseSshKeyBuilder builder() {
        return new GitHubGrantCredentialAuthorizationsResponseSshKeyBuilder();
    }

    public static GitHubGrantCredentialAuthorizationsResponseSshKeyBuilder builder(final GitHubGrantCredentialAuthorizationsResponseSshKey from) {
        return new GitHubGrantCredentialAuthorizationsResponseSshKeyBuilder()
                .credentialId(from.credentialId())
                .credentialType(from.credentialType())
                .fingerprint(from.fingerprint())
                .organizations(from.organizations());
    }

    public GitHubGrantCredentialAuthorizationsResponseSshKeyBuilder credentialId(final long credentialId) {
        this.credentialId = credentialId;
        return this;
    }

    public GitHubGrantCredentialAuthorizationsResponseSshKeyBuilder credentialType(final GitHubGrantCredentialAuthorizationsCredentialType credentialType) {
        this.credentialType = credentialType;
        return this;
    }

    public GitHubGrantCredentialAuthorizationsResponseSshKeyBuilder fingerprint(final String fingerprint) {
        this.fingerprint = fingerprint;
        return this;
    }

    public GitHubGrantCredentialAuthorizationsResponseSshKeyBuilder organizations(final List<String> organizations) {
        this.organizations = organizations;
        return this;
    }

    public GitHubGrantCredentialAuthorizationsResponseSshKey build() {
        return new GitHubGrantCredentialAuthorizationsResponseSshKey(credentialId, credentialType, fingerprint, organizations);
    }
}
