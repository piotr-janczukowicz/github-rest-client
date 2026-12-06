package io.github.piotr_janczukowicz.github.api.enterpriseteams;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubBulkRemoveEnterpriseTeamOrganizationsPayloadBuilder {

    private List<String> organizationSlugs;

    private GitHubBulkRemoveEnterpriseTeamOrganizationsPayloadBuilder() {}

    public static GitHubBulkRemoveEnterpriseTeamOrganizationsPayloadBuilder builder() {
        return new GitHubBulkRemoveEnterpriseTeamOrganizationsPayloadBuilder();
    }

    public static GitHubBulkRemoveEnterpriseTeamOrganizationsPayloadBuilder builder(final GitHubBulkRemoveEnterpriseTeamOrganizationsPayload from) {
        return new GitHubBulkRemoveEnterpriseTeamOrganizationsPayloadBuilder()
                .organizationSlugs(from.organizationSlugs());
    }

    public GitHubBulkRemoveEnterpriseTeamOrganizationsPayloadBuilder organizationSlugs(final List<String> organizationSlugs) {
        this.organizationSlugs = organizationSlugs;
        return this;
    }

    public GitHubBulkRemoveEnterpriseTeamOrganizationsPayload build() {
        return new GitHubBulkRemoveEnterpriseTeamOrganizationsPayload(organizationSlugs);
    }
}
