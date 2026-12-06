package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubActionsHostedRunnerBuilder {

    private long id;
    private String name;
    private Long runnerGroupId;
    private GitHubActionsHostedRunnerPoolImage imageDetails;
    private GitHubActionsHostedRunnerMachineSpec machineSizeDetails;
    private GitHubHostedRunnerStatus status;
    private String platform;
    private Integer maximumRunners;
    private boolean publicIpEnabled;
    private List<GitHubPublicIp> publicIps;
    private Instant lastActiveOn;
    private Boolean imageGen;

    private GitHubActionsHostedRunnerBuilder() {}

    public static GitHubActionsHostedRunnerBuilder builder() {
        return new GitHubActionsHostedRunnerBuilder();
    }

    public static GitHubActionsHostedRunnerBuilder builder(final GitHubActionsHostedRunner from) {
        return new GitHubActionsHostedRunnerBuilder()
                .id(from.id())
                .name(from.name())
                .runnerGroupId(from.runnerGroupId())
                .imageDetails(from.imageDetails())
                .machineSizeDetails(from.machineSizeDetails())
                .status(from.status())
                .platform(from.platform())
                .maximumRunners(from.maximumRunners())
                .publicIpEnabled(from.publicIpEnabled())
                .publicIps(from.publicIps())
                .lastActiveOn(from.lastActiveOn())
                .imageGen(from.imageGen());
    }

    public GitHubActionsHostedRunnerBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubActionsHostedRunnerBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubActionsHostedRunnerBuilder runnerGroupId(final Long runnerGroupId) {
        this.runnerGroupId = runnerGroupId;
        return this;
    }

    public GitHubActionsHostedRunnerBuilder imageDetails(final GitHubActionsHostedRunnerPoolImage imageDetails) {
        this.imageDetails = imageDetails;
        return this;
    }

    public GitHubActionsHostedRunnerBuilder machineSizeDetails(final GitHubActionsHostedRunnerMachineSpec machineSizeDetails) {
        this.machineSizeDetails = machineSizeDetails;
        return this;
    }

    public GitHubActionsHostedRunnerBuilder status(final GitHubHostedRunnerStatus status) {
        this.status = status;
        return this;
    }

    public GitHubActionsHostedRunnerBuilder platform(final String platform) {
        this.platform = platform;
        return this;
    }

    public GitHubActionsHostedRunnerBuilder maximumRunners(final Integer maximumRunners) {
        this.maximumRunners = maximumRunners;
        return this;
    }

    public GitHubActionsHostedRunnerBuilder publicIpEnabled(final boolean publicIpEnabled) {
        this.publicIpEnabled = publicIpEnabled;
        return this;
    }

    public GitHubActionsHostedRunnerBuilder publicIps(final List<GitHubPublicIp> publicIps) {
        this.publicIps = publicIps;
        return this;
    }

    public GitHubActionsHostedRunnerBuilder lastActiveOn(final Instant lastActiveOn) {
        this.lastActiveOn = lastActiveOn;
        return this;
    }

    public GitHubActionsHostedRunnerBuilder imageGen(final Boolean imageGen) {
        this.imageGen = imageGen;
        return this;
    }

    public GitHubActionsHostedRunner build() {
        return new GitHubActionsHostedRunner(id, name, runnerGroupId, imageDetails, machineSizeDetails, status, platform, maximumRunners, publicIpEnabled, publicIps, lastActiveOn, imageGen);
    }
}
