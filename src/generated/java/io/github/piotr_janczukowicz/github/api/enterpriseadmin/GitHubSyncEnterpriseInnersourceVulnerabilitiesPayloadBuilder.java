package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubSyncEnterpriseInnersourceVulnerabilitiesPayloadBuilder {

    private List<GitHubOsvVulnerability> vulnerabilities;

    private GitHubSyncEnterpriseInnersourceVulnerabilitiesPayloadBuilder() {}

    public static GitHubSyncEnterpriseInnersourceVulnerabilitiesPayloadBuilder builder() {
        return new GitHubSyncEnterpriseInnersourceVulnerabilitiesPayloadBuilder();
    }

    public static GitHubSyncEnterpriseInnersourceVulnerabilitiesPayloadBuilder builder(final GitHubSyncEnterpriseInnersourceVulnerabilitiesPayload from) {
        return new GitHubSyncEnterpriseInnersourceVulnerabilitiesPayloadBuilder()
                .vulnerabilities(from.vulnerabilities());
    }

    public GitHubSyncEnterpriseInnersourceVulnerabilitiesPayloadBuilder vulnerabilities(final List<GitHubOsvVulnerability> vulnerabilities) {
        this.vulnerabilities = vulnerabilities;
        return this;
    }

    public GitHubSyncEnterpriseInnersourceVulnerabilitiesPayload build() {
        return new GitHubSyncEnterpriseInnersourceVulnerabilitiesPayload(vulnerabilities);
    }
}
