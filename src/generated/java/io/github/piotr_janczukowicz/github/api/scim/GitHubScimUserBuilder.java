package io.github.piotr_janczukowicz.github.api.scim;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubScimUserBuilder {

    private List<String> schemas;
    private String id;
    private String externalId;
    private String userName;
    private String profileUrl;
    private String displayName;
    private GitHubScimUserName name;
    private List<GitHubScimUserEmail> emails;
    private boolean active;
    private GitHubScimUserMeta meta;
    private Long organizationId;
    private List<GitHubScimUserOperation> operations;
    private List<GitHubScimUserGroup> groups;
    private List<GitHubScimUserRole> roles;

    private GitHubScimUserBuilder() {}

    public static GitHubScimUserBuilder builder() {
        return new GitHubScimUserBuilder();
    }

    public static GitHubScimUserBuilder builder(final GitHubScimUser from) {
        return new GitHubScimUserBuilder()
                .schemas(from.schemas())
                .id(from.id())
                .externalId(from.externalId())
                .userName(from.userName())
                .profileUrl(from.profileUrl())
                .displayName(from.displayName())
                .name(from.name())
                .emails(from.emails())
                .active(from.active())
                .meta(from.meta())
                .organizationId(from.organizationId())
                .operations(from.operations())
                .groups(from.groups())
                .roles(from.roles());
    }

    public GitHubScimUserBuilder schemas(final List<String> schemas) {
        this.schemas = schemas;
        return this;
    }

    public GitHubScimUserBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubScimUserBuilder externalId(final String externalId) {
        this.externalId = externalId;
        return this;
    }

    public GitHubScimUserBuilder userName(final String userName) {
        this.userName = userName;
        return this;
    }

    public GitHubScimUserBuilder profileUrl(final String profileUrl) {
        this.profileUrl = profileUrl;
        return this;
    }

    public GitHubScimUserBuilder displayName(final String displayName) {
        this.displayName = displayName;
        return this;
    }

    public GitHubScimUserBuilder name(final GitHubScimUserName name) {
        this.name = name;
        return this;
    }

    public GitHubScimUserBuilder emails(final List<GitHubScimUserEmail> emails) {
        this.emails = emails;
        return this;
    }

    public GitHubScimUserBuilder active(final boolean active) {
        this.active = active;
        return this;
    }

    public GitHubScimUserBuilder meta(final GitHubScimUserMeta meta) {
        this.meta = meta;
        return this;
    }

    public GitHubScimUserBuilder organizationId(final Long organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitHubScimUserBuilder operations(final List<GitHubScimUserOperation> operations) {
        this.operations = operations;
        return this;
    }

    public GitHubScimUserBuilder groups(final List<GitHubScimUserGroup> groups) {
        this.groups = groups;
        return this;
    }

    public GitHubScimUserBuilder roles(final List<GitHubScimUserRole> roles) {
        this.roles = roles;
        return this;
    }

    public GitHubScimUser build() {
        return new GitHubScimUser(schemas, id, externalId, userName, profileUrl, displayName, name, emails, active, meta, organizationId, operations, groups, roles);
    }
}
