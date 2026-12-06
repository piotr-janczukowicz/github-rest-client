package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRemoveResourceFromCostCenterPayloadBuilder {

    private List<String> users;
    private List<String> organizations;
    private List<String> repositories;
    private List<String> enterpriseTeams;

    private GitHubRemoveResourceFromCostCenterPayloadBuilder() {}

    public static GitHubRemoveResourceFromCostCenterPayloadBuilder builder() {
        return new GitHubRemoveResourceFromCostCenterPayloadBuilder();
    }

    public static GitHubRemoveResourceFromCostCenterPayloadBuilder builder(final GitHubRemoveResourceFromCostCenterPayload from) {
        return new GitHubRemoveResourceFromCostCenterPayloadBuilder()
                .users(from.users())
                .organizations(from.organizations())
                .repositories(from.repositories())
                .enterpriseTeams(from.enterpriseTeams());
    }

    public GitHubRemoveResourceFromCostCenterPayloadBuilder users(final List<String> users) {
        this.users = users;
        return this;
    }

    public GitHubRemoveResourceFromCostCenterPayloadBuilder organizations(final List<String> organizations) {
        this.organizations = organizations;
        return this;
    }

    public GitHubRemoveResourceFromCostCenterPayloadBuilder repositories(final List<String> repositories) {
        this.repositories = repositories;
        return this;
    }

    public GitHubRemoveResourceFromCostCenterPayloadBuilder enterpriseTeams(final List<String> enterpriseTeams) {
        this.enterpriseTeams = enterpriseTeams;
        return this;
    }

    public GitHubRemoveResourceFromCostCenterPayload build() {
        return new GitHubRemoveResourceFromCostCenterPayload(users, organizations, repositories, enterpriseTeams);
    }
}
