package io.github.piotr_janczukowicz.github.api.enterpriseteams;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitHubEnterpriseTeamsApi {

    private final LazyValue<GitHubEnterpriseTeamApi> enterpriseTeam;
    private final LazyValue<GitHubEnterpriseTeamMembersApi> enterpriseTeamMembers;
    private final LazyValue<GitHubEnterpriseTeamOrganizationsApi> enterpriseTeamOrganizations;

    public GitHubEnterpriseTeamsApi(final GitHubCaller caller) {
        requireNonNull(caller, "caller");
        this.enterpriseTeam = new LazyValue<>(() -> new GitHubEnterpriseTeamApi(caller));
        this.enterpriseTeamMembers = new LazyValue<>(() -> new GitHubEnterpriseTeamMembersApi(caller));
        this.enterpriseTeamOrganizations = new LazyValue<>(() -> new GitHubEnterpriseTeamOrganizationsApi(caller));
    }

    public GitHubEnterpriseTeamApi enterpriseTeam() {
        return enterpriseTeam.get();
    }

    public GitHubEnterpriseTeamMembersApi enterpriseTeamMembers() {
        return enterpriseTeamMembers.get();
    }

    public GitHubEnterpriseTeamOrganizationsApi enterpriseTeamOrganizations() {
        return enterpriseTeamOrganizations.get();
    }
}
