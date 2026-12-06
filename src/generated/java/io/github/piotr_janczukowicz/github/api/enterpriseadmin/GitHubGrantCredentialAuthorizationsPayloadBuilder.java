package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubGrantCredentialAuthorizationsPayloadBuilder {

    private GitHubGrantCredentialAuthorizationsCredentialId credentialId;
    private GitHubGrantCredentialAuthorizationsCredentialType credentialType;
    private List<String> organizations;

    private GitHubGrantCredentialAuthorizationsPayloadBuilder() {}

    public static GitHubGrantCredentialAuthorizationsPayloadBuilder builder() {
        return new GitHubGrantCredentialAuthorizationsPayloadBuilder();
    }

    public static GitHubGrantCredentialAuthorizationsPayloadBuilder builder(final GitHubGrantCredentialAuthorizationsPayload from) {
        return new GitHubGrantCredentialAuthorizationsPayloadBuilder()
                .credentialId(from.credentialId())
                .credentialType(from.credentialType())
                .organizations(from.organizations());
    }

    public GitHubGrantCredentialAuthorizationsPayloadBuilder credentialId(final GitHubGrantCredentialAuthorizationsCredentialId credentialId) {
        this.credentialId = credentialId;
        return this;
    }

    public GitHubGrantCredentialAuthorizationsPayloadBuilder credentialType(final GitHubGrantCredentialAuthorizationsCredentialType credentialType) {
        this.credentialType = credentialType;
        return this;
    }

    public GitHubGrantCredentialAuthorizationsPayloadBuilder organizations(final List<String> organizations) {
        this.organizations = organizations;
        return this;
    }

    public GitHubGrantCredentialAuthorizationsPayload build() {
        return new GitHubGrantCredentialAuthorizationsPayload(credentialId, credentialType, organizations);
    }
}
