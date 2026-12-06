package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubManageConfigApplyStatusNodeBuilder {

    private String runId;
    private String hostname;
    private Boolean running;
    private Boolean successful;

    private GitHubManageConfigApplyStatusNodeBuilder() {}

    public static GitHubManageConfigApplyStatusNodeBuilder builder() {
        return new GitHubManageConfigApplyStatusNodeBuilder();
    }

    public static GitHubManageConfigApplyStatusNodeBuilder builder(final GitHubManageConfigApplyStatusNode from) {
        return new GitHubManageConfigApplyStatusNodeBuilder()
                .runId(from.runId())
                .hostname(from.hostname())
                .running(from.running())
                .successful(from.successful());
    }

    public GitHubManageConfigApplyStatusNodeBuilder runId(final String runId) {
        this.runId = runId;
        return this;
    }

    public GitHubManageConfigApplyStatusNodeBuilder hostname(final String hostname) {
        this.hostname = hostname;
        return this;
    }

    public GitHubManageConfigApplyStatusNodeBuilder running(final Boolean running) {
        this.running = running;
        return this;
    }

    public GitHubManageConfigApplyStatusNodeBuilder successful(final Boolean successful) {
        this.successful = successful;
        return this;
    }

    public GitHubManageConfigApplyStatusNode build() {
        return new GitHubManageConfigApplyStatusNode(runId, hostname, running, successful);
    }
}
