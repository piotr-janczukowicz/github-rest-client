package io.github.piotr_janczukowicz.github.api.apps;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubIntegrationInstallationRequestAccount;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;

@Generated
public final class GitHubIntegrationInstallationRequestBuilder {

    private long id;
    private String nodeId;
    private GitHubIntegrationInstallationRequestAccount account;
    private GitHubSimpleUser requester;
    private Instant createdAt;

    private GitHubIntegrationInstallationRequestBuilder() {}

    public static GitHubIntegrationInstallationRequestBuilder builder() {
        return new GitHubIntegrationInstallationRequestBuilder();
    }

    public static GitHubIntegrationInstallationRequestBuilder builder(final GitHubIntegrationInstallationRequest from) {
        return new GitHubIntegrationInstallationRequestBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .account(from.account())
                .requester(from.requester())
                .createdAt(from.createdAt());
    }

    public GitHubIntegrationInstallationRequestBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubIntegrationInstallationRequestBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubIntegrationInstallationRequestBuilder account(final GitHubIntegrationInstallationRequestAccount account) {
        this.account = account;
        return this;
    }

    public GitHubIntegrationInstallationRequestBuilder requester(final GitHubSimpleUser requester) {
        this.requester = requester;
        return this;
    }

    public GitHubIntegrationInstallationRequestBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubIntegrationInstallationRequest build() {
        return new GitHubIntegrationInstallationRequest(id, nodeId, account, requester, createdAt);
    }
}
