package io.github.piotr_janczukowicz.github.api.campaigns;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCreateCampaignCodeScanningAlertBuilder {

    private long repositoryId;
    private List<Integer> alertNumbers;

    private GitHubCreateCampaignCodeScanningAlertBuilder() {}

    public static GitHubCreateCampaignCodeScanningAlertBuilder builder() {
        return new GitHubCreateCampaignCodeScanningAlertBuilder();
    }

    public static GitHubCreateCampaignCodeScanningAlertBuilder builder(final GitHubCreateCampaignCodeScanningAlert from) {
        return new GitHubCreateCampaignCodeScanningAlertBuilder()
                .repositoryId(from.repositoryId())
                .alertNumbers(from.alertNumbers());
    }

    public GitHubCreateCampaignCodeScanningAlertBuilder repositoryId(final long repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubCreateCampaignCodeScanningAlertBuilder alertNumbers(final List<Integer> alertNumbers) {
        this.alertNumbers = alertNumbers;
        return this;
    }

    public GitHubCreateCampaignCodeScanningAlert build() {
        return new GitHubCreateCampaignCodeScanningAlert(repositoryId, alertNumbers);
    }
}
