package io.github.piotr_janczukowicz.github.api.campaigns;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.api.common.GitHubTeam;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubCampaignSummaryBuilder {

    private int number;
    private Instant createdAt;
    private Instant updatedAt;
    private String name;
    private String description;
    private List<GitHubSimpleUser> managers;
    private List<GitHubTeam> teamManagers;
    private Instant publishedAt;
    private Instant endsAt;
    private Instant closedAt;
    private GitHubCampaignState state;
    private String contactLink;
    private GitHubCampaignSummaryAlertStats alertStats;

    private GitHubCampaignSummaryBuilder() {}

    public static GitHubCampaignSummaryBuilder builder() {
        return new GitHubCampaignSummaryBuilder();
    }

    public static GitHubCampaignSummaryBuilder builder(final GitHubCampaignSummary from) {
        return new GitHubCampaignSummaryBuilder()
                .number(from.number())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .name(from.name())
                .description(from.description())
                .managers(from.managers())
                .teamManagers(from.teamManagers())
                .publishedAt(from.publishedAt())
                .endsAt(from.endsAt())
                .closedAt(from.closedAt())
                .state(from.state())
                .contactLink(from.contactLink())
                .alertStats(from.alertStats());
    }

    public GitHubCampaignSummaryBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubCampaignSummaryBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubCampaignSummaryBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubCampaignSummaryBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCampaignSummaryBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubCampaignSummaryBuilder managers(final List<GitHubSimpleUser> managers) {
        this.managers = managers;
        return this;
    }

    public GitHubCampaignSummaryBuilder teamManagers(final List<GitHubTeam> teamManagers) {
        this.teamManagers = teamManagers;
        return this;
    }

    public GitHubCampaignSummaryBuilder publishedAt(final Instant publishedAt) {
        this.publishedAt = publishedAt;
        return this;
    }

    public GitHubCampaignSummaryBuilder endsAt(final Instant endsAt) {
        this.endsAt = endsAt;
        return this;
    }

    public GitHubCampaignSummaryBuilder closedAt(final Instant closedAt) {
        this.closedAt = closedAt;
        return this;
    }

    public GitHubCampaignSummaryBuilder state(final GitHubCampaignState state) {
        this.state = state;
        return this;
    }

    public GitHubCampaignSummaryBuilder contactLink(final String contactLink) {
        this.contactLink = contactLink;
        return this;
    }

    public GitHubCampaignSummaryBuilder alertStats(final GitHubCampaignSummaryAlertStats alertStats) {
        this.alertStats = alertStats;
        return this;
    }

    public GitHubCampaignSummary build() {
        return new GitHubCampaignSummary(number, createdAt, updatedAt, name, description, managers, teamManagers, publishedAt, endsAt, closedAt, state, contactLink, alertStats);
    }
}
