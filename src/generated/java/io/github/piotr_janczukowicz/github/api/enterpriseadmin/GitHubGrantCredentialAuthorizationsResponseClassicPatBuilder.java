package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubGrantCredentialAuthorizationsResponseClassicPatBuilder {

    private long credentialId;
    private GitHubGrantCredentialAuthorizationsCredentialType credentialType;
    private List<String> organizations;

    private GitHubGrantCredentialAuthorizationsResponseClassicPatBuilder() {}

    public static GitHubGrantCredentialAuthorizationsResponseClassicPatBuilder builder() {
        return new GitHubGrantCredentialAuthorizationsResponseClassicPatBuilder();
    }

    public static GitHubGrantCredentialAuthorizationsResponseClassicPatBuilder builder(final GitHubGrantCredentialAuthorizationsResponseClassicPat from) {
        return new GitHubGrantCredentialAuthorizationsResponseClassicPatBuilder()
                .credentialId(from.credentialId())
                .credentialType(from.credentialType())
                .organizations(from.organizations());
    }

    public GitHubGrantCredentialAuthorizationsResponseClassicPatBuilder credentialId(final long credentialId) {
        this.credentialId = credentialId;
        return this;
    }

    public GitHubGrantCredentialAuthorizationsResponseClassicPatBuilder credentialType(final GitHubGrantCredentialAuthorizationsCredentialType credentialType) {
        this.credentialType = credentialType;
        return this;
    }

    public GitHubGrantCredentialAuthorizationsResponseClassicPatBuilder organizations(final List<String> organizations) {
        this.organizations = organizations;
        return this;
    }

    public GitHubGrantCredentialAuthorizationsResponseClassicPat build() {
        return new GitHubGrantCredentialAuthorizationsResponseClassicPat(credentialId, credentialType, organizations);
    }
}
