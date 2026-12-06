package io.github.piotr_janczukowicz.github.api.campaigns;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCreateCampaignSecretScanningAlertBuilder {

    private long repositoryId;
    private List<Integer> alertNumbers;

    private GitHubCreateCampaignSecretScanningAlertBuilder() {}

    public static GitHubCreateCampaignSecretScanningAlertBuilder builder() {
        return new GitHubCreateCampaignSecretScanningAlertBuilder();
    }

    public static GitHubCreateCampaignSecretScanningAlertBuilder builder(final GitHubCreateCampaignSecretScanningAlert from) {
        return new GitHubCreateCampaignSecretScanningAlertBuilder()
                .repositoryId(from.repositoryId())
                .alertNumbers(from.alertNumbers());
    }

    public GitHubCreateCampaignSecretScanningAlertBuilder repositoryId(final long repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubCreateCampaignSecretScanningAlertBuilder alertNumbers(final List<Integer> alertNumbers) {
        this.alertNumbers = alertNumbers;
        return this;
    }

    public GitHubCreateCampaignSecretScanningAlert build() {
        return new GitHubCreateCampaignSecretScanningAlert(repositoryId, alertNumbers);
    }
}
