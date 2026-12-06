package io.github.piotr_janczukowicz.github.api.checks;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubUpdateCheckRunPayloadBuilder {

    private String name;
    private String detailsUrl;
    private String externalId;
    private Instant startedAt;
    private GitHubUpdateCheckRunStatus status;
    private GitHubUpdateCheckRunConclusion conclusion;
    private Instant completedAt;
    private GitHubUpdateCheckRunOutput output;
    private List<GitHubUpdateCheckRunAction> actions;

    private GitHubUpdateCheckRunPayloadBuilder() {}

    public static GitHubUpdateCheckRunPayloadBuilder builder() {
        return new GitHubUpdateCheckRunPayloadBuilder();
    }

    public static GitHubUpdateCheckRunPayloadBuilder builder(final GitHubUpdateCheckRunPayload from) {
        return new GitHubUpdateCheckRunPayloadBuilder()
                .name(from.name())
                .detailsUrl(from.detailsUrl())
                .externalId(from.externalId())
                .startedAt(from.startedAt())
                .status(from.status())
                .conclusion(from.conclusion())
                .completedAt(from.completedAt())
                .output(from.output())
                .actions(from.actions());
    }

    public GitHubUpdateCheckRunPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateCheckRunPayloadBuilder detailsUrl(final String detailsUrl) {
        this.detailsUrl = detailsUrl;
        return this;
    }

    public GitHubUpdateCheckRunPayloadBuilder externalId(final String externalId) {
        this.externalId = externalId;
        return this;
    }

    public GitHubUpdateCheckRunPayloadBuilder startedAt(final Instant startedAt) {
        this.startedAt = startedAt;
        return this;
    }

    public GitHubUpdateCheckRunPayloadBuilder status(final GitHubUpdateCheckRunStatus status) {
        this.status = status;
        return this;
    }

    public GitHubUpdateCheckRunPayloadBuilder conclusion(final GitHubUpdateCheckRunConclusion conclusion) {
        this.conclusion = conclusion;
        return this;
    }

    public GitHubUpdateCheckRunPayloadBuilder completedAt(final Instant completedAt) {
        this.completedAt = completedAt;
        return this;
    }

    public GitHubUpdateCheckRunPayloadBuilder output(final GitHubUpdateCheckRunOutput output) {
        this.output = output;
        return this;
    }

    public GitHubUpdateCheckRunPayloadBuilder actions(final List<GitHubUpdateCheckRunAction> actions) {
        this.actions = actions;
        return this;
    }

    public GitHubUpdateCheckRunPayload build() {
        return new GitHubUpdateCheckRunPayload(name, detailsUrl, externalId, startedAt, status, conclusion, completedAt, output, actions);
    }
}
