package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubManageUpgradeStatusBuilder {

    private String hostname;
    private String uuid;
    private String releaseVersion;
    private String releaseSha;
    private GitHubManageUpgradeStatusStatus status;
    private GitHubManageUpgradeStatusPreUpgradeStatus preUpgradeStatus;
    private String upgradeLastCompletedStep;
    private Boolean isRunning;
    private Boolean failed;
    private List<GitHubManageUpgradeStatusStep> steps;
    private List<String> messages;
    private String error;

    private GitHubManageUpgradeStatusBuilder() {}

    public static GitHubManageUpgradeStatusBuilder builder() {
        return new GitHubManageUpgradeStatusBuilder();
    }

    public static GitHubManageUpgradeStatusBuilder builder(final GitHubManageUpgradeStatus from) {
        return new GitHubManageUpgradeStatusBuilder()
                .hostname(from.hostname())
                .uuid(from.uuid())
                .releaseVersion(from.releaseVersion())
                .releaseSha(from.releaseSha())
                .status(from.status())
                .preUpgradeStatus(from.preUpgradeStatus())
                .upgradeLastCompletedStep(from.upgradeLastCompletedStep())
                .isRunning(from.isRunning())
                .failed(from.failed())
                .steps(from.steps())
                .messages(from.messages())
                .error(from.error());
    }

    public GitHubManageUpgradeStatusBuilder hostname(final String hostname) {
        this.hostname = hostname;
        return this;
    }

    public GitHubManageUpgradeStatusBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public GitHubManageUpgradeStatusBuilder releaseVersion(final String releaseVersion) {
        this.releaseVersion = releaseVersion;
        return this;
    }

    public GitHubManageUpgradeStatusBuilder releaseSha(final String releaseSha) {
        this.releaseSha = releaseSha;
        return this;
    }

    public GitHubManageUpgradeStatusBuilder status(final GitHubManageUpgradeStatusStatus status) {
        this.status = status;
        return this;
    }

    public GitHubManageUpgradeStatusBuilder preUpgradeStatus(final GitHubManageUpgradeStatusPreUpgradeStatus preUpgradeStatus) {
        this.preUpgradeStatus = preUpgradeStatus;
        return this;
    }

    public GitHubManageUpgradeStatusBuilder upgradeLastCompletedStep(final String upgradeLastCompletedStep) {
        this.upgradeLastCompletedStep = upgradeLastCompletedStep;
        return this;
    }

    public GitHubManageUpgradeStatusBuilder isRunning(final Boolean isRunning) {
        this.isRunning = isRunning;
        return this;
    }

    public GitHubManageUpgradeStatusBuilder failed(final Boolean failed) {
        this.failed = failed;
        return this;
    }

    public GitHubManageUpgradeStatusBuilder steps(final List<GitHubManageUpgradeStatusStep> steps) {
        this.steps = steps;
        return this;
    }

    public GitHubManageUpgradeStatusBuilder messages(final List<String> messages) {
        this.messages = messages;
        return this;
    }

    public GitHubManageUpgradeStatusBuilder error(final String error) {
        this.error = error;
        return this;
    }

    public GitHubManageUpgradeStatus build() {
        return new GitHubManageUpgradeStatus(hostname, uuid, releaseVersion, releaseSha, status, preUpgradeStatus, upgradeLastCompletedStep, isRunning, failed, steps, messages, error);
    }
}
