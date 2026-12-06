package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRunnerBuilder {

    private long id;
    private Long runnerGroupId;
    private String name;
    private String os;
    private String status;
    private boolean busy;
    private List<GitHubRunnerLabel> labels;
    private Boolean ephemeral;
    private String version;

    private GitHubRunnerBuilder() {}

    public static GitHubRunnerBuilder builder() {
        return new GitHubRunnerBuilder();
    }

    public static GitHubRunnerBuilder builder(final GitHubRunner from) {
        return new GitHubRunnerBuilder()
                .id(from.id())
                .runnerGroupId(from.runnerGroupId())
                .name(from.name())
                .os(from.os())
                .status(from.status())
                .busy(from.busy())
                .labels(from.labels())
                .ephemeral(from.ephemeral())
                .version(from.version());
    }

    public GitHubRunnerBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubRunnerBuilder runnerGroupId(final Long runnerGroupId) {
        this.runnerGroupId = runnerGroupId;
        return this;
    }

    public GitHubRunnerBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubRunnerBuilder os(final String os) {
        this.os = os;
        return this;
    }

    public GitHubRunnerBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitHubRunnerBuilder busy(final boolean busy) {
        this.busy = busy;
        return this;
    }

    public GitHubRunnerBuilder labels(final List<GitHubRunnerLabel> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubRunnerBuilder ephemeral(final Boolean ephemeral) {
        this.ephemeral = ephemeral;
        return this;
    }

    public GitHubRunnerBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitHubRunner build() {
        return new GitHubRunner(id, runnerGroupId, name, os, status, busy, labels, ephemeral, version);
    }
}
