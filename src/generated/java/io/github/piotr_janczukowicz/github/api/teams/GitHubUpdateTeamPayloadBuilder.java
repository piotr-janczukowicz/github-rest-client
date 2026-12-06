package io.github.piotr_janczukowicz.github.api.teams;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubUpdateTeamPayloadBuilder {

    private String name;
    private String description;
    private GitHubTeamPrivacy privacy;
    private GitHubTeamNotificationSetting notificationSetting;
    private GitHubTeamLegacyPermission permission;
    private OptionalNull<Long> parentTeamId;
    private OptionalNull<String> parentTeamSlug;

    private GitHubUpdateTeamPayloadBuilder() {}

    public static GitHubUpdateTeamPayloadBuilder builder() {
        return new GitHubUpdateTeamPayloadBuilder();
    }

    public static GitHubUpdateTeamPayloadBuilder builder(final GitHubUpdateTeamPayload from) {
        return new GitHubUpdateTeamPayloadBuilder()
                .name(from.name())
                .description(from.description())
                .privacy(from.privacy())
                .notificationSetting(from.notificationSetting())
                .permission(from.permission())
                .parentTeamId(from.parentTeamId())
                .parentTeamSlug(from.parentTeamSlug());
    }

    public GitHubUpdateTeamPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateTeamPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubUpdateTeamPayloadBuilder privacy(final GitHubTeamPrivacy privacy) {
        this.privacy = privacy;
        return this;
    }

    public GitHubUpdateTeamPayloadBuilder notificationSetting(final GitHubTeamNotificationSetting notificationSetting) {
        this.notificationSetting = notificationSetting;
        return this;
    }

    public GitHubUpdateTeamPayloadBuilder permission(final GitHubTeamLegacyPermission permission) {
        this.permission = permission;
        return this;
    }

    public GitHubUpdateTeamPayloadBuilder parentTeamId(final OptionalNull<Long> parentTeamId) {
        this.parentTeamId = parentTeamId;
        return this;
    }

    public GitHubUpdateTeamPayloadBuilder parentTeamSlug(final OptionalNull<String> parentTeamSlug) {
        this.parentTeamSlug = parentTeamSlug;
        return this;
    }

    public GitHubUpdateTeamPayload build() {
        return new GitHubUpdateTeamPayload(name, description, privacy, notificationSetting, permission, parentTeamId, parentTeamSlug);
    }
}
