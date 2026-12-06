package io.github.piotr_janczukowicz.github.api.codesecurity;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubAttachEnterpriseConfigurationPayloadBuilder {

    private GitHubAttachEnterpriseConfigurationScope scope;

    private GitHubAttachEnterpriseConfigurationPayloadBuilder() {}

    public static GitHubAttachEnterpriseConfigurationPayloadBuilder builder() {
        return new GitHubAttachEnterpriseConfigurationPayloadBuilder();
    }

    public static GitHubAttachEnterpriseConfigurationPayloadBuilder builder(final GitHubAttachEnterpriseConfigurationPayload from) {
        return new GitHubAttachEnterpriseConfigurationPayloadBuilder()
                .scope(from.scope());
    }

    public GitHubAttachEnterpriseConfigurationPayloadBuilder scope(final GitHubAttachEnterpriseConfigurationScope scope) {
        this.scope = scope;
        return this;
    }

    public GitHubAttachEnterpriseConfigurationPayload build() {
        return new GitHubAttachEnterpriseConfigurationPayload(scope);
    }
}
