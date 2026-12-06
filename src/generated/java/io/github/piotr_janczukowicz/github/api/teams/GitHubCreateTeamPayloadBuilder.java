package io.github.piotr_janczukowicz.github.api.teams;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCreateTeamPayloadBuilder {

    private String name;
    private String description;
    private List<String> maintainers;
    private List<String> repoNames;
    private GitHubTeamPrivacy privacy;
    private GitHubTeamNotificationSetting notificationSetting;
    private Long parentTeamId;
    private String parentTeamSlug;
    private String ldapDn;

    private GitHubCreateTeamPayloadBuilder() {}

    public static GitHubCreateTeamPayloadBuilder builder() {
        return new GitHubCreateTeamPayloadBuilder();
    }

    public static GitHubCreateTeamPayloadBuilder builder(final GitHubCreateTeamPayload from) {
        return new GitHubCreateTeamPayloadBuilder()
                .name(from.name())
                .description(from.description())
                .maintainers(from.maintainers())
                .repoNames(from.repoNames())
                .privacy(from.privacy())
                .notificationSetting(from.notificationSetting())
                .parentTeamId(from.parentTeamId())
                .parentTeamSlug(from.parentTeamSlug())
                .ldapDn(from.ldapDn());
    }

    public GitHubCreateTeamPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateTeamPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubCreateTeamPayloadBuilder maintainers(final List<String> maintainers) {
        this.maintainers = maintainers;
        return this;
    }

    public GitHubCreateTeamPayloadBuilder repoNames(final List<String> repoNames) {
        this.repoNames = repoNames;
        return this;
    }

    public GitHubCreateTeamPayloadBuilder privacy(final GitHubTeamPrivacy privacy) {
        this.privacy = privacy;
        return this;
    }

    public GitHubCreateTeamPayloadBuilder notificationSetting(final GitHubTeamNotificationSetting notificationSetting) {
        this.notificationSetting = notificationSetting;
        return this;
    }

    public GitHubCreateTeamPayloadBuilder parentTeamId(final Long parentTeamId) {
        this.parentTeamId = parentTeamId;
        return this;
    }

    public GitHubCreateTeamPayloadBuilder parentTeamSlug(final String parentTeamSlug) {
        this.parentTeamSlug = parentTeamSlug;
        return this;
    }

    public GitHubCreateTeamPayloadBuilder ldapDn(final String ldapDn) {
        this.ldapDn = ldapDn;
        return this;
    }

    public GitHubCreateTeamPayload build() {
        return new GitHubCreateTeamPayload(name, description, maintainers, repoNames, privacy, notificationSetting, parentTeamId, parentTeamSlug, ldapDn);
    }
}
