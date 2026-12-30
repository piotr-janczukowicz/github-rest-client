package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubTriggerVersionUpdatePayloadBuilder {

    private String packageEcosystem;
    private String directory;
    private String targetBranch;

    private GitHubTriggerVersionUpdatePayloadBuilder() {}

    public static GitHubTriggerVersionUpdatePayloadBuilder builder() {
        return new GitHubTriggerVersionUpdatePayloadBuilder();
    }

    public static GitHubTriggerVersionUpdatePayloadBuilder builder(final GitHubTriggerVersionUpdatePayload from) {
        return new GitHubTriggerVersionUpdatePayloadBuilder()
                .packageEcosystem(from.packageEcosystem())
                .directory(from.directory())
                .targetBranch(from.targetBranch());
    }

    public GitHubTriggerVersionUpdatePayloadBuilder packageEcosystem(final String packageEcosystem) {
        this.packageEcosystem = packageEcosystem;
        return this;
    }

    public GitHubTriggerVersionUpdatePayloadBuilder directory(final String directory) {
        this.directory = directory;
        return this;
    }

    public GitHubTriggerVersionUpdatePayloadBuilder targetBranch(final String targetBranch) {
        this.targetBranch = targetBranch;
        return this;
    }

    public GitHubTriggerVersionUpdatePayload build() {
        return new GitHubTriggerVersionUpdatePayload(packageEcosystem, directory, targetBranch);
    }
}
