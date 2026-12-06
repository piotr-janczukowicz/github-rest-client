package io.github.piotr_janczukowicz.github.api.campaigns;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubCreateCampaignPayloadBuilder {

    private String name;
    private String description;
    private List<String> managers;
    private List<String> teamManagers;
    private Instant endsAt;
    private OptionalNull<String> contactLink;
    private OptionalNull<List<GitHubCreateCampaignCodeScanningAlert>> codeScanningAlerts;
    private OptionalNull<List<GitHubCreateCampaignSecretScanningAlert>> secretScanningAlerts;
    private Boolean generateIssues;

    private GitHubCreateCampaignPayloadBuilder() {}

    public static GitHubCreateCampaignPayloadBuilder builder() {
        return new GitHubCreateCampaignPayloadBuilder();
    }

    public static GitHubCreateCampaignPayloadBuilder builder(final GitHubCreateCampaignPayload from) {
        return new GitHubCreateCampaignPayloadBuilder()
                .name(from.name())
                .description(from.description())
                .managers(from.managers())
                .teamManagers(from.teamManagers())
                .endsAt(from.endsAt())
                .contactLink(from.contactLink())
                .codeScanningAlerts(from.codeScanningAlerts())
                .secretScanningAlerts(from.secretScanningAlerts())
                .generateIssues(from.generateIssues());
    }

    public GitHubCreateCampaignPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateCampaignPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitHubCreateCampaignPayloadBuilder managers(final List<String> managers) {
        this.managers = managers;
        return this;
    }

    public GitHubCreateCampaignPayloadBuilder teamManagers(final List<String> teamManagers) {
        this.teamManagers = teamManagers;
        return this;
    }

    public GitHubCreateCampaignPayloadBuilder endsAt(final Instant endsAt) {
        this.endsAt = endsAt;
        return this;
    }

    public GitHubCreateCampaignPayloadBuilder contactLink(final OptionalNull<String> contactLink) {
        this.contactLink = contactLink;
        return this;
    }

    public GitHubCreateCampaignPayloadBuilder codeScanningAlerts(final OptionalNull<List<GitHubCreateCampaignCodeScanningAlert>> codeScanningAlerts) {
        this.codeScanningAlerts = codeScanningAlerts;
        return this;
    }

    public GitHubCreateCampaignPayloadBuilder secretScanningAlerts(final OptionalNull<List<GitHubCreateCampaignSecretScanningAlert>> secretScanningAlerts) {
        this.secretScanningAlerts = secretScanningAlerts;
        return this;
    }

    public GitHubCreateCampaignPayloadBuilder generateIssues(final Boolean generateIssues) {
        this.generateIssues = generateIssues;
        return this;
    }

    public GitHubCreateCampaignPayload build() {
        return new GitHubCreateCampaignPayload(name, description, managers, teamManagers, endsAt, contactLink, codeScanningAlerts, secretScanningAlerts, generateIssues);
    }
}
