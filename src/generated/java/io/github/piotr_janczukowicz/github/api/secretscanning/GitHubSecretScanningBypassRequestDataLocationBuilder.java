package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSecretScanningBypassRequestDataLocationBuilder {

    private String branch;
    private String commit;
    private String path;

    private GitHubSecretScanningBypassRequestDataLocationBuilder() {}

    public static GitHubSecretScanningBypassRequestDataLocationBuilder builder() {
        return new GitHubSecretScanningBypassRequestDataLocationBuilder();
    }

    public static GitHubSecretScanningBypassRequestDataLocationBuilder builder(final GitHubSecretScanningBypassRequestDataLocation from) {
        return new GitHubSecretScanningBypassRequestDataLocationBuilder()
                .branch(from.branch())
                .commit(from.commit())
                .path(from.path());
    }

    public GitHubSecretScanningBypassRequestDataLocationBuilder branch(final String branch) {
        this.branch = branch;
        return this;
    }

    public GitHubSecretScanningBypassRequestDataLocationBuilder commit(final String commit) {
        this.commit = commit;
        return this;
    }

    public GitHubSecretScanningBypassRequestDataLocationBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubSecretScanningBypassRequestDataLocation build() {
        return new GitHubSecretScanningBypassRequestDataLocation(branch, commit, path);
    }
}
