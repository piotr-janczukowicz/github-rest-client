package io.github.piotr_janczukowicz.github.api.checks;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubCreateCheckRunPayloadBuilder {

    private String name;
    private String headSha;
    private String detailsUrl;
    private String externalId;
    private GitHubCreateCheckRunStatus status;
    private Instant startedAt;
    private GitHubCreateCheckRunConclusion conclusion;
    private Instant completedAt;
    private GitHubCreateCheckRunOutput output;
    private List<GitHubCreateCheckRunAction> actions;

    private GitHubCreateCheckRunPayloadBuilder() {}

    public static GitHubCreateCheckRunPayloadBuilder builder() {
        return new GitHubCreateCheckRunPayloadBuilder();
    }

    public static GitHubCreateCheckRunPayloadBuilder builder(final GitHubCreateCheckRunPayload from) {
        return new GitHubCreateCheckRunPayloadBuilder()
                .name(from.name())
                .headSha(from.headSha())
                .detailsUrl(from.detailsUrl())
                .externalId(from.externalId())
                .status(from.status())
                .startedAt(from.startedAt())
                .conclusion(from.conclusion())
                .completedAt(from.completedAt())
                .output(from.output())
                .actions(from.actions());
    }

    public GitHubCreateCheckRunPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateCheckRunPayloadBuilder headSha(final String headSha) {
        this.headSha = headSha;
        return this;
    }

    public GitHubCreateCheckRunPayloadBuilder detailsUrl(final String detailsUrl) {
        this.detailsUrl = detailsUrl;
        return this;
    }

    public GitHubCreateCheckRunPayloadBuilder externalId(final String externalId) {
        this.externalId = externalId;
        return this;
    }

    public GitHubCreateCheckRunPayloadBuilder status(final GitHubCreateCheckRunStatus status) {
        this.status = status;
        return this;
    }

    public GitHubCreateCheckRunPayloadBuilder startedAt(final Instant startedAt) {
        this.startedAt = startedAt;
        return this;
    }

    public GitHubCreateCheckRunPayloadBuilder conclusion(final GitHubCreateCheckRunConclusion conclusion) {
        this.conclusion = conclusion;
        return this;
    }

    public GitHubCreateCheckRunPayloadBuilder completedAt(final Instant completedAt) {
        this.completedAt = completedAt;
        return this;
    }

    public GitHubCreateCheckRunPayloadBuilder output(final GitHubCreateCheckRunOutput output) {
        this.output = output;
        return this;
    }

    public GitHubCreateCheckRunPayloadBuilder actions(final List<GitHubCreateCheckRunAction> actions) {
        this.actions = actions;
        return this;
    }

    public GitHubCreateCheckRunPayload build() {
        return new GitHubCreateCheckRunPayload(name, headSha, detailsUrl, externalId, status, startedAt, conclusion, completedAt, output, actions);
    }
}
