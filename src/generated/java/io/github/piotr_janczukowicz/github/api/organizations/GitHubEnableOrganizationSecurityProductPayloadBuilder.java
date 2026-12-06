package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnableOrganizationSecurityProductPayloadBuilder {

    private GitHubOrganizationSecurityProductQuerySuite querySuite;

    private GitHubEnableOrganizationSecurityProductPayloadBuilder() {}

    public static GitHubEnableOrganizationSecurityProductPayloadBuilder builder() {
        return new GitHubEnableOrganizationSecurityProductPayloadBuilder();
    }

    public static GitHubEnableOrganizationSecurityProductPayloadBuilder builder(final GitHubEnableOrganizationSecurityProductPayload from) {
        return new GitHubEnableOrganizationSecurityProductPayloadBuilder()
                .querySuite(from.querySuite());
    }

    public GitHubEnableOrganizationSecurityProductPayloadBuilder querySuite(final GitHubOrganizationSecurityProductQuerySuite querySuite) {
        this.querySuite = querySuite;
        return this;
    }

    public GitHubEnableOrganizationSecurityProductPayload build() {
        return new GitHubEnableOrganizationSecurityProductPayload(querySuite);
    }
}
