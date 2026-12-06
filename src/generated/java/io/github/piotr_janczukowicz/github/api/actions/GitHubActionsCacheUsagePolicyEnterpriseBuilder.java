package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubActionsCacheUsagePolicyEnterpriseBuilder {

    private Integer repoCacheSizeLimitInGb;
    private Integer maxRepoCacheSizeLimitInGb;

    private GitHubActionsCacheUsagePolicyEnterpriseBuilder() {}

    public static GitHubActionsCacheUsagePolicyEnterpriseBuilder builder() {
        return new GitHubActionsCacheUsagePolicyEnterpriseBuilder();
    }

    public static GitHubActionsCacheUsagePolicyEnterpriseBuilder builder(final GitHubActionsCacheUsagePolicyEnterprise from) {
        return new GitHubActionsCacheUsagePolicyEnterpriseBuilder()
                .repoCacheSizeLimitInGb(from.repoCacheSizeLimitInGb())
                .maxRepoCacheSizeLimitInGb(from.maxRepoCacheSizeLimitInGb());
    }

    public GitHubActionsCacheUsagePolicyEnterpriseBuilder repoCacheSizeLimitInGb(final Integer repoCacheSizeLimitInGb) {
        this.repoCacheSizeLimitInGb = repoCacheSizeLimitInGb;
        return this;
    }

    public GitHubActionsCacheUsagePolicyEnterpriseBuilder maxRepoCacheSizeLimitInGb(final Integer maxRepoCacheSizeLimitInGb) {
        this.maxRepoCacheSizeLimitInGb = maxRepoCacheSizeLimitInGb;
        return this;
    }

    public GitHubActionsCacheUsagePolicyEnterprise build() {
        return new GitHubActionsCacheUsagePolicyEnterprise(repoCacheSizeLimitInGb, maxRepoCacheSizeLimitInGb);
    }
}
