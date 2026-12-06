package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubOrganizationSimple;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.util.List;

@Generated
public final class GitHubOrgMembershipBuilder {

    private String url;
    private GitHubOrgMembershipState state;
    private GitHubOrgMembershipRole role;
    private Boolean directMembership;
    private List<String> enterpriseTeamsProvidingIndirectMembership;
    private String organizationUrl;
    private GitHubOrganizationSimple organization;
    private GitHubSimpleUser user;
    private GitHubOrgMembershipPermissions permissions;

    private GitHubOrgMembershipBuilder() {}

    public static GitHubOrgMembershipBuilder builder() {
        return new GitHubOrgMembershipBuilder();
    }

    public static GitHubOrgMembershipBuilder builder(final GitHubOrgMembership from) {
        return new GitHubOrgMembershipBuilder()
                .url(from.url())
                .state(from.state())
                .role(from.role())
                .directMembership(from.directMembership())
                .enterpriseTeamsProvidingIndirectMembership(from.enterpriseTeamsProvidingIndirectMembership())
                .organizationUrl(from.organizationUrl())
                .organization(from.organization())
                .user(from.user())
                .permissions(from.permissions());
    }

    public GitHubOrgMembershipBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubOrgMembershipBuilder state(final GitHubOrgMembershipState state) {
        this.state = state;
        return this;
    }

    public GitHubOrgMembershipBuilder role(final GitHubOrgMembershipRole role) {
        this.role = role;
        return this;
    }

    public GitHubOrgMembershipBuilder directMembership(final Boolean directMembership) {
        this.directMembership = directMembership;
        return this;
    }

    public GitHubOrgMembershipBuilder enterpriseTeamsProvidingIndirectMembership(final List<String> enterpriseTeamsProvidingIndirectMembership) {
        this.enterpriseTeamsProvidingIndirectMembership = enterpriseTeamsProvidingIndirectMembership;
        return this;
    }

    public GitHubOrgMembershipBuilder organizationUrl(final String organizationUrl) {
        this.organizationUrl = organizationUrl;
        return this;
    }

    public GitHubOrgMembershipBuilder organization(final GitHubOrganizationSimple organization) {
        this.organization = organization;
        return this;
    }

    public GitHubOrgMembershipBuilder user(final GitHubSimpleUser user) {
        this.user = user;
        return this;
    }

    public GitHubOrgMembershipBuilder permissions(final GitHubOrgMembershipPermissions permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitHubOrgMembership build() {
        return new GitHubOrgMembership(url, state, role, directMembership, enterpriseTeamsProvidingIndirectMembership, organizationUrl, organization, user, permissions);
    }
}
