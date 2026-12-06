package io.github.piotr_janczukowicz.github.api.enterpriseteams;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubBulkAddEnterpriseTeamOrganizationsPayloadBuilder {

    private List<String> organizationSlugs;

    private GitHubBulkAddEnterpriseTeamOrganizationsPayloadBuilder() {}

    public static GitHubBulkAddEnterpriseTeamOrganizationsPayloadBuilder builder() {
        return new GitHubBulkAddEnterpriseTeamOrganizationsPayloadBuilder();
    }

    public static GitHubBulkAddEnterpriseTeamOrganizationsPayloadBuilder builder(final GitHubBulkAddEnterpriseTeamOrganizationsPayload from) {
        return new GitHubBulkAddEnterpriseTeamOrganizationsPayloadBuilder()
                .organizationSlugs(from.organizationSlugs());
    }

    public GitHubBulkAddEnterpriseTeamOrganizationsPayloadBuilder organizationSlugs(final List<String> organizationSlugs) {
        this.organizationSlugs = organizationSlugs;
        return this;
    }

    public GitHubBulkAddEnterpriseTeamOrganizationsPayload build() {
        return new GitHubBulkAddEnterpriseTeamOrganizationsPayload(organizationSlugs);
    }
}
