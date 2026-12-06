package io.github.piotr_janczukowicz.github.api.enterpriseteams;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubUpdateEnterpriseTeamPayloadBuilder {

    private OptionalNull<String> name;
    private OptionalNull<String> description;
    private GitHubUpdateEnterpriseTeamSyncToOrganizations syncToOrganizations;
    private GitHubUpdateEnterpriseTeamOrganizationSelectionType organizationSelectionType;
    private OptionalNull<String> groupId;
    private GitHubUpdateEnterpriseTeamNotificationSetting notificationSetting;

    private GitHubUpdateEnterpriseTeamPayloadBuilder() {}

    public static GitHubUpdateEnterpriseTeamPayloadBuilder builder() {
        return new GitHubUpdateEnterpriseTeamPayloadBuilder();
    }

    public static GitHubUpdateEnterpriseTeamPayloadBuilder builder(final GitHubUpdateEnterpriseTeamPayload from) {
        return new GitHubUpdateEnterpriseTeamPayloadBuilder()
                .name(from.name())
                .description(from.description())
                .syncToOrganizations(from.syncToOrganizations())
                .organizationSelectionType(from.organizationSelectionType())
                .groupId(from.groupId())
                .notificationSetting(from.notificationSetting());
    }

    public GitHubUpdateEnterpriseTeamPayloadBuilder name(final OptionalNull<String> name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateEnterpriseTeamPayloadBuilder description(final OptionalNull<String> description) {
        this.description = description;
        return this;
    }

    public GitHubUpdateEnterpriseTeamPayloadBuilder syncToOrganizations(final GitHubUpdateEnterpriseTeamSyncToOrganizations syncToOrganizations) {
        this.syncToOrganizations = syncToOrganizations;
        return this;
    }

    public GitHubUpdateEnterpriseTeamPayloadBuilder organizationSelectionType(final GitHubUpdateEnterpriseTeamOrganizationSelectionType organizationSelectionType) {
        this.organizationSelectionType = organizationSelectionType;
        return this;
    }

    public GitHubUpdateEnterpriseTeamPayloadBuilder groupId(final OptionalNull<String> groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitHubUpdateEnterpriseTeamPayloadBuilder notificationSetting(final GitHubUpdateEnterpriseTeamNotificationSetting notificationSetting) {
        this.notificationSetting = notificationSetting;
        return this;
    }

    public GitHubUpdateEnterpriseTeamPayload build() {
        return new GitHubUpdateEnterpriseTeamPayload(name, description, syncToOrganizations, organizationSelectionType, groupId, notificationSetting);
    }
}
