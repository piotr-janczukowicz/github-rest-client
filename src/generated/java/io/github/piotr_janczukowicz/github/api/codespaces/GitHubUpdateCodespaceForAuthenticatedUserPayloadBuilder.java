package io.github.piotr_janczukowicz.github.api.codespaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateCodespaceForAuthenticatedUserPayloadBuilder {

    private String machine;
    private String displayName;
    private List<String> recentFolders;

    private GitHubUpdateCodespaceForAuthenticatedUserPayloadBuilder() {}

    public static GitHubUpdateCodespaceForAuthenticatedUserPayloadBuilder builder() {
        return new GitHubUpdateCodespaceForAuthenticatedUserPayloadBuilder();
    }

    public static GitHubUpdateCodespaceForAuthenticatedUserPayloadBuilder builder(final GitHubUpdateCodespaceForAuthenticatedUserPayload from) {
        return new GitHubUpdateCodespaceForAuthenticatedUserPayloadBuilder()
                .machine(from.machine())
                .displayName(from.displayName())
                .recentFolders(from.recentFolders());
    }

    public GitHubUpdateCodespaceForAuthenticatedUserPayloadBuilder machine(final String machine) {
        this.machine = machine;
        return this;
    }

    public GitHubUpdateCodespaceForAuthenticatedUserPayloadBuilder displayName(final String displayName) {
        this.displayName = displayName;
        return this;
    }

    public GitHubUpdateCodespaceForAuthenticatedUserPayloadBuilder recentFolders(final List<String> recentFolders) {
        this.recentFolders = recentFolders;
        return this;
    }

    public GitHubUpdateCodespaceForAuthenticatedUserPayload build() {
        return new GitHubUpdateCodespaceForAuthenticatedUserPayload(machine, displayName, recentFolders);
    }
}
