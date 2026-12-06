package io.github.piotr_janczukowicz.github.api.teams;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubUpdateTeamLegacyPayloadBuilder {

    private String name;
    private String description;
    private GitHubTeamPrivacy privacy;
    private GitHubTeamNotificationSetting notificationSetting;
    private GitHubTeamLegacyPermission permission;
    private OptionalNull<Long> parentTeamId;
    private OptionalNull<String> parentTeamSlug;

    private GitHubUpdateTeamLegacyPayloadBuilder() {}

    public static GitHubUpdateTeamLegacyPayloadBuilder builder() {
        return new GitHubUpdateTeamLegacyPayloadBuilder();
    }

    public static GitHubUpdateTeamLegacyPayloadBuilder builder(final GitHubUpdateTeamLegacyPayload from) {
        return new GitHubUpdateTeamLegacyPayloadBuilder()
                .name(from.name())
                .description(from.description())
                .privacy(from.privacy())
                .notificationSetting(from.notificationSetting())
                .permission(from.permission())
                .parentTeamId(from.parentTeamId())
                .parentTeamSlug(from.parentTeamSlug());
    }

    public GitHubUpdateTeamLegacyPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateTeamLegacyPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubUpdateTeamLegacyPayloadBuilder privacy(final GitHubTeamPrivacy privacy) {
        this.privacy = privacy;
        return this;
    }

    public GitHubUpdateTeamLegacyPayloadBuilder notificationSetting(final GitHubTeamNotificationSetting notificationSetting) {
        this.notificationSetting = notificationSetting;
        return this;
    }

    public GitHubUpdateTeamLegacyPayloadBuilder permission(final GitHubTeamLegacyPermission permission) {
        this.permission = permission;
        return this;
    }

    public GitHubUpdateTeamLegacyPayloadBuilder parentTeamId(final OptionalNull<Long> parentTeamId) {
        this.parentTeamId = parentTeamId;
        return this;
    }

    public GitHubUpdateTeamLegacyPayloadBuilder parentTeamSlug(final OptionalNull<String> parentTeamSlug) {
        this.parentTeamSlug = parentTeamSlug;
        return this;
    }

    public GitHubUpdateTeamLegacyPayload build() {
        return new GitHubUpdateTeamLegacyPayload(name, description, privacy, notificationSetting, permission, parentTeamId, parentTeamSlug);
    }
}
