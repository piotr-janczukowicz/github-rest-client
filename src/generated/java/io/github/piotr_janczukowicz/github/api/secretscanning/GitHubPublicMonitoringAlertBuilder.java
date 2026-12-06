package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubPublicMonitoringAlertGist;
import io.github.piotr_janczukowicz.github.api.common.GitHubPublicMonitoringAlertRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;

@Generated
public final class GitHubPublicMonitoringAlertBuilder {

    private int number;
    private String url;
    private String secretType;
    private String secretTypeDisplayName;
    private GitHubPublicMonitoringAlertValidity validity;
    private Instant createdAt;
    private GitHubSecretScanningAlertState state;
    private GitHubPublicMonitoringAlertResolution resolution;
    private GitHubSimpleUser resolvedBy;
    private Instant resolvedAt;
    private String resolutionComment;
    private String secret;
    private GitHubPublicMonitoringAlertRepository repository;
    private GitHubPublicMonitoringAlertGist gist;
    private GitHubPublicMonitoringAlertAttribution attribution;

    private GitHubPublicMonitoringAlertBuilder() {}

    public static GitHubPublicMonitoringAlertBuilder builder() {
        return new GitHubPublicMonitoringAlertBuilder();
    }

    public static GitHubPublicMonitoringAlertBuilder builder(final GitHubPublicMonitoringAlert from) {
        return new GitHubPublicMonitoringAlertBuilder()
                .number(from.number())
                .url(from.url())
                .secretType(from.secretType())
                .secretTypeDisplayName(from.secretTypeDisplayName())
                .validity(from.validity())
                .createdAt(from.createdAt())
                .state(from.state())
                .resolution(from.resolution())
                .resolvedBy(from.resolvedBy())
                .resolvedAt(from.resolvedAt())
                .resolutionComment(from.resolutionComment())
                .secret(from.secret())
                .repository(from.repository())
                .gist(from.gist())
                .attribution(from.attribution());
    }

    public GitHubPublicMonitoringAlertBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubPublicMonitoringAlertBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubPublicMonitoringAlertBuilder secretType(final String secretType) {
        this.secretType = secretType;
        return this;
    }

    public GitHubPublicMonitoringAlertBuilder secretTypeDisplayName(final String secretTypeDisplayName) {
        this.secretTypeDisplayName = secretTypeDisplayName;
        return this;
    }

    public GitHubPublicMonitoringAlertBuilder validity(final GitHubPublicMonitoringAlertValidity validity) {
        this.validity = validity;
        return this;
    }

    public GitHubPublicMonitoringAlertBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubPublicMonitoringAlertBuilder state(final GitHubSecretScanningAlertState state) {
        this.state = state;
        return this;
    }

    public GitHubPublicMonitoringAlertBuilder resolution(final GitHubPublicMonitoringAlertResolution resolution) {
        this.resolution = resolution;
        return this;
    }

    public GitHubPublicMonitoringAlertBuilder resolvedBy(final GitHubSimpleUser resolvedBy) {
        this.resolvedBy = resolvedBy;
        return this;
    }

    public GitHubPublicMonitoringAlertBuilder resolvedAt(final Instant resolvedAt) {
        this.resolvedAt = resolvedAt;
        return this;
    }

    public GitHubPublicMonitoringAlertBuilder resolutionComment(final String resolutionComment) {
        this.resolutionComment = resolutionComment;
        return this;
    }

    public GitHubPublicMonitoringAlertBuilder secret(final String secret) {
        this.secret = secret;
        return this;
    }

    public GitHubPublicMonitoringAlertBuilder repository(final GitHubPublicMonitoringAlertRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubPublicMonitoringAlertBuilder gist(final GitHubPublicMonitoringAlertGist gist) {
        this.gist = gist;
        return this;
    }

    public GitHubPublicMonitoringAlertBuilder attribution(final GitHubPublicMonitoringAlertAttribution attribution) {
        this.attribution = attribution;
        return this;
    }

    public GitHubPublicMonitoringAlert build() {
        return new GitHubPublicMonitoringAlert(number, url, secretType, secretTypeDisplayName, validity, createdAt, state, resolution, resolvedBy, resolvedAt, resolutionComment, secret, repository, gist, attribution);
    }
}
