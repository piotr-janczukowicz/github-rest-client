package io.github.piotr_janczukowicz.github.api.scim;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubProvisionAndInviteUserPayloadBuilder {

    private String userName;
    private String displayName;
    private GitHubProvisionAndInviteUserName name;
    private List<GitHubProvisionAndInviteUserEmail> emails;
    private List<String> schemas;
    private String externalId;
    private List<String> groups;
    private Boolean active;

    private GitHubProvisionAndInviteUserPayloadBuilder() {}

    public static GitHubProvisionAndInviteUserPayloadBuilder builder() {
        return new GitHubProvisionAndInviteUserPayloadBuilder();
    }

    public static GitHubProvisionAndInviteUserPayloadBuilder builder(final GitHubProvisionAndInviteUserPayload from) {
        return new GitHubProvisionAndInviteUserPayloadBuilder()
                .userName(from.userName())
                .displayName(from.displayName())
                .name(from.name())
                .emails(from.emails())
                .schemas(from.schemas())
                .externalId(from.externalId())
                .groups(from.groups())
                .active(from.active());
    }

    public GitHubProvisionAndInviteUserPayloadBuilder userName(final String userName) {
        this.userName = userName;
        return this;
    }

    public GitHubProvisionAndInviteUserPayloadBuilder displayName(final String displayName) {
        this.displayName = displayName;
        return this;
    }

    public GitHubProvisionAndInviteUserPayloadBuilder name(final GitHubProvisionAndInviteUserName name) {
        this.name = name;
        return this;
    }

    public GitHubProvisionAndInviteUserPayloadBuilder emails(final List<GitHubProvisionAndInviteUserEmail> emails) {
        this.emails = emails;
        return this;
    }

    public GitHubProvisionAndInviteUserPayloadBuilder schemas(final List<String> schemas) {
        this.schemas = schemas;
        return this;
    }

    public GitHubProvisionAndInviteUserPayloadBuilder externalId(final String externalId) {
        this.externalId = externalId;
        return this;
    }

    public GitHubProvisionAndInviteUserPayloadBuilder groups(final List<String> groups) {
        this.groups = groups;
        return this;
    }

    public GitHubProvisionAndInviteUserPayloadBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitHubProvisionAndInviteUserPayload build() {
        return new GitHubProvisionAndInviteUserPayload(userName, displayName, name, emails, schemas, externalId, groups, active);
    }
}
