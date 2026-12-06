package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCreateEnterpriseTokenInventoryExportPayloadBuilder {

    private List<String> tokenTypes;
    private GitHubCreateEnterpriseTokenInventoryExportAuthorizationState authorizationState;
    private String owner;
    private String organization;
    private String application;

    private GitHubCreateEnterpriseTokenInventoryExportPayloadBuilder() {}

    public static GitHubCreateEnterpriseTokenInventoryExportPayloadBuilder builder() {
        return new GitHubCreateEnterpriseTokenInventoryExportPayloadBuilder();
    }

    public static GitHubCreateEnterpriseTokenInventoryExportPayloadBuilder builder(final GitHubCreateEnterpriseTokenInventoryExportPayload from) {
        return new GitHubCreateEnterpriseTokenInventoryExportPayloadBuilder()
                .tokenTypes(from.tokenTypes())
                .authorizationState(from.authorizationState())
                .owner(from.owner())
                .organization(from.organization())
                .application(from.application());
    }

    public GitHubCreateEnterpriseTokenInventoryExportPayloadBuilder tokenTypes(final List<String> tokenTypes) {
        this.tokenTypes = tokenTypes;
        return this;
    }

    public GitHubCreateEnterpriseTokenInventoryExportPayloadBuilder authorizationState(final GitHubCreateEnterpriseTokenInventoryExportAuthorizationState authorizationState) {
        this.authorizationState = authorizationState;
        return this;
    }

    public GitHubCreateEnterpriseTokenInventoryExportPayloadBuilder owner(final String owner) {
        this.owner = owner;
        return this;
    }

    public GitHubCreateEnterpriseTokenInventoryExportPayloadBuilder organization(final String organization) {
        this.organization = organization;
        return this;
    }

    public GitHubCreateEnterpriseTokenInventoryExportPayloadBuilder application(final String application) {
        this.application = application;
        return this;
    }

    public GitHubCreateEnterpriseTokenInventoryExportPayload build() {
        return new GitHubCreateEnterpriseTokenInventoryExportPayload(tokenTypes, authorizationState, owner, organization, application);
    }
}
