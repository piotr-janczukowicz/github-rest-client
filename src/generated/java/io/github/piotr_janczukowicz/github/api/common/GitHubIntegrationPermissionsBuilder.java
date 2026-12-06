package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitHubIntegrationPermissionsBuilder {

    private String issues;
    private String checks;
    private String metadata;
    private String contents;
    private String deployments;
    private Map<String, String> additionalProperties;

    private GitHubIntegrationPermissionsBuilder() {}

    public static GitHubIntegrationPermissionsBuilder builder() {
        return new GitHubIntegrationPermissionsBuilder();
    }

    public static GitHubIntegrationPermissionsBuilder builder(final GitHubIntegrationPermissions from) {
        return new GitHubIntegrationPermissionsBuilder()
                .issues(from.issues())
                .checks(from.checks())
                .metadata(from.metadata())
                .contents(from.contents())
                .deployments(from.deployments())
                .additionalProperties(from.additionalProperties());
    }

    public GitHubIntegrationPermissionsBuilder issues(final String issues) {
        this.issues = issues;
        return this;
    }

    public GitHubIntegrationPermissionsBuilder checks(final String checks) {
        this.checks = checks;
        return this;
    }

    public GitHubIntegrationPermissionsBuilder metadata(final String metadata) {
        this.metadata = metadata;
        return this;
    }

    public GitHubIntegrationPermissionsBuilder contents(final String contents) {
        this.contents = contents;
        return this;
    }

    public GitHubIntegrationPermissionsBuilder deployments(final String deployments) {
        this.deployments = deployments;
        return this;
    }

    public GitHubIntegrationPermissionsBuilder additionalProperties(final Map<String, String> additionalProperties) {
        this.additionalProperties = additionalProperties;
        return this;
    }

    public GitHubIntegrationPermissions build() {
        return new GitHubIntegrationPermissions(issues, checks, metadata, contents, deployments, additionalProperties);
    }
}
