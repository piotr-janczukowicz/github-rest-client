package io.github.piotr_janczukowicz.github.api.enterpriseteams;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubCreateEnterpriseTeamPayloadBuilder {

    private String name;
    private OptionalNull<String> description;
    private GitHubCreateEnterpriseTeamSyncToOrganizations syncToOrganizations;
    private GitHubCreateEnterpriseTeamOrganizationSelectionType organizationSelectionType;
    private OptionalNull<String> groupId;
    private GitHubCreateEnterpriseTeamNotificationSetting notificationSetting;

    private GitHubCreateEnterpriseTeamPayloadBuilder() {}

    public static GitHubCreateEnterpriseTeamPayloadBuilder builder() {
        return new GitHubCreateEnterpriseTeamPayloadBuilder();
    }

    public static GitHubCreateEnterpriseTeamPayloadBuilder builder(final GitHubCreateEnterpriseTeamPayload from) {
        return new GitHubCreateEnterpriseTeamPayloadBuilder()
                .name(from.name())
                .description(from.description())
                .syncToOrganizations(from.syncToOrganizations())
                .organizationSelectionType(from.organizationSelectionType())
                .groupId(from.groupId())
                .notificationSetting(from.notificationSetting());
    }

    public GitHubCreateEnterpriseTeamPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateEnterpriseTeamPayloadBuilder description(final OptionalNull<String> description) {
        this.description = description;
        return this;
    }

    public GitHubCreateEnterpriseTeamPayloadBuilder syncToOrganizations(final GitHubCreateEnterpriseTeamSyncToOrganizations syncToOrganizations) {
        this.syncToOrganizations = syncToOrganizations;
        return this;
    }

    public GitHubCreateEnterpriseTeamPayloadBuilder organizationSelectionType(final GitHubCreateEnterpriseTeamOrganizationSelectionType organizationSelectionType) {
        this.organizationSelectionType = organizationSelectionType;
        return this;
    }

    public GitHubCreateEnterpriseTeamPayloadBuilder groupId(final OptionalNull<String> groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitHubCreateEnterpriseTeamPayloadBuilder notificationSetting(final GitHubCreateEnterpriseTeamNotificationSetting notificationSetting) {
        this.notificationSetting = notificationSetting;
        return this;
    }

    public GitHubCreateEnterpriseTeamPayload build() {
        return new GitHubCreateEnterpriseTeamPayload(name, description, syncToOrganizations, organizationSelectionType, groupId, notificationSetting);
    }
}
