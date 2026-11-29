package io.github.piotr_janczukowicz.github.api.enterpriseteams;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitHubEnterpriseTeamsApi {

    private final LazyValue<GitHubEnterpriseTeamApi> enterpriseTeam;
    private final LazyValue<GitHubEnterpriseTeamsEnterpriseTeamMembersApi> enterpriseTeamMembers;
    private final LazyValue<GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApi> enterpriseTeamOrganizations;

    public GitHubEnterpriseTeamsApi(final GitHubCaller caller) {
        requireNonNull(caller, "caller");
        this.enterpriseTeam = new LazyValue<>(() -> new GitHubEnterpriseTeamApi(caller));
        this.enterpriseTeamMembers = new LazyValue<>(() -> new GitHubEnterpriseTeamsEnterpriseTeamMembersApi(caller));
        this.enterpriseTeamOrganizations =
                new LazyValue<>(() -> new GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApi(caller));
    }

    public GitHubEnterpriseTeamApi enterpriseTeam() {
        return enterpriseTeam.get();
    }

    public GitHubEnterpriseTeamsEnterpriseTeamMembersApi enterpriseTeamMembers() {
        return enterpriseTeamMembers.get();
    }

    public GitHubEnterpriseTeamsEnterpriseTeamOrganizationsApi enterpriseTeamOrganizations() {
        return enterpriseTeamOrganizations.get();
    }
}
