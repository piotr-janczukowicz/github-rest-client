package io.github.piotr_janczukowicz.github.api.scim;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubSetInformationForProvisionedUserPayloadBuilder {

    private List<String> schemas;
    private String displayName;
    private String externalId;
    private List<String> groups;
    private Boolean active;
    private String userName;
    private GitHubSetInformationForProvisionedUserName name;
    private List<GitHubSetInformationForProvisionedUserEmail> emails;

    private GitHubSetInformationForProvisionedUserPayloadBuilder() {}

    public static GitHubSetInformationForProvisionedUserPayloadBuilder builder() {
        return new GitHubSetInformationForProvisionedUserPayloadBuilder();
    }

    public static GitHubSetInformationForProvisionedUserPayloadBuilder builder(final GitHubSetInformationForProvisionedUserPayload from) {
        return new GitHubSetInformationForProvisionedUserPayloadBuilder()
                .schemas(from.schemas())
                .displayName(from.displayName())
                .externalId(from.externalId())
                .groups(from.groups())
                .active(from.active())
                .userName(from.userName())
                .name(from.name())
                .emails(from.emails());
    }

    public GitHubSetInformationForProvisionedUserPayloadBuilder schemas(final List<String> schemas) {
        this.schemas = schemas;
        return this;
    }

    public GitHubSetInformationForProvisionedUserPayloadBuilder displayName(final String displayName) {
        this.displayName = displayName;
        return this;
    }

    public GitHubSetInformationForProvisionedUserPayloadBuilder externalId(final String externalId) {
        this.externalId = externalId;
        return this;
    }

    public GitHubSetInformationForProvisionedUserPayloadBuilder groups(final List<String> groups) {
        this.groups = groups;
        return this;
    }

    public GitHubSetInformationForProvisionedUserPayloadBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitHubSetInformationForProvisionedUserPayloadBuilder userName(final String userName) {
        this.userName = userName;
        return this;
    }

    public GitHubSetInformationForProvisionedUserPayloadBuilder name(final GitHubSetInformationForProvisionedUserName name) {
        this.name = name;
        return this;
    }

    public GitHubSetInformationForProvisionedUserPayloadBuilder emails(final List<GitHubSetInformationForProvisionedUserEmail> emails) {
        this.emails = emails;
        return this;
    }

    public GitHubSetInformationForProvisionedUserPayload build() {
        return new GitHubSetInformationForProvisionedUserPayload(schemas, displayName, externalId, groups, active, userName, name, emails);
    }
}
