package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubActionsHostedRunnerCustomImageVersionBuilder {

    private String version;
    private String state;
    private int sizeGb;
    private Instant createdOn;
    private String stateDetails;

    private GitHubActionsHostedRunnerCustomImageVersionBuilder() {}

    public static GitHubActionsHostedRunnerCustomImageVersionBuilder builder() {
        return new GitHubActionsHostedRunnerCustomImageVersionBuilder();
    }

    public static GitHubActionsHostedRunnerCustomImageVersionBuilder builder(final GitHubActionsHostedRunnerCustomImageVersion from) {
        return new GitHubActionsHostedRunnerCustomImageVersionBuilder()
                .version(from.version())
                .state(from.state())
                .sizeGb(from.sizeGb())
                .createdOn(from.createdOn())
                .stateDetails(from.stateDetails());
    }

    public GitHubActionsHostedRunnerCustomImageVersionBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitHubActionsHostedRunnerCustomImageVersionBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitHubActionsHostedRunnerCustomImageVersionBuilder sizeGb(final int sizeGb) {
        this.sizeGb = sizeGb;
        return this;
    }

    public GitHubActionsHostedRunnerCustomImageVersionBuilder createdOn(final Instant createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    public GitHubActionsHostedRunnerCustomImageVersionBuilder stateDetails(final String stateDetails) {
        this.stateDetails = stateDetails;
        return this;
    }

    public GitHubActionsHostedRunnerCustomImageVersion build() {
        return new GitHubActionsHostedRunnerCustomImageVersion(version, state, sizeGb, createdOn, stateDetails);
    }
}
