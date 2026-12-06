package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAddResourceToCostCenterPayloadBuilder {

    private List<String> users;
    private List<String> organizations;
    private List<String> repositories;
    private List<String> enterpriseTeams;

    private GitHubAddResourceToCostCenterPayloadBuilder() {}

    public static GitHubAddResourceToCostCenterPayloadBuilder builder() {
        return new GitHubAddResourceToCostCenterPayloadBuilder();
    }

    public static GitHubAddResourceToCostCenterPayloadBuilder builder(final GitHubAddResourceToCostCenterPayload from) {
        return new GitHubAddResourceToCostCenterPayloadBuilder()
                .users(from.users())
                .organizations(from.organizations())
                .repositories(from.repositories())
                .enterpriseTeams(from.enterpriseTeams());
    }

    public GitHubAddResourceToCostCenterPayloadBuilder users(final List<String> users) {
        this.users = users;
        return this;
    }

    public GitHubAddResourceToCostCenterPayloadBuilder organizations(final List<String> organizations) {
        this.organizations = organizations;
        return this;
    }

    public GitHubAddResourceToCostCenterPayloadBuilder repositories(final List<String> repositories) {
        this.repositories = repositories;
        return this;
    }

    public GitHubAddResourceToCostCenterPayloadBuilder enterpriseTeams(final List<String> enterpriseTeams) {
        this.enterpriseTeams = enterpriseTeams;
        return this;
    }

    public GitHubAddResourceToCostCenterPayload build() {
        return new GitHubAddResourceToCostCenterPayload(users, organizations, repositories, enterpriseTeams);
    }
}
