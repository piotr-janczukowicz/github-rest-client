package io.github.piotr_janczukowicz.github.api.codespaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCodespaceRuntimeConstraintsBuilder {

    private List<String> allowedPortPrivacySettings;

    private GitHubCodespaceRuntimeConstraintsBuilder() {}

    public static GitHubCodespaceRuntimeConstraintsBuilder builder() {
        return new GitHubCodespaceRuntimeConstraintsBuilder();
    }

    public static GitHubCodespaceRuntimeConstraintsBuilder builder(final GitHubCodespaceRuntimeConstraints from) {
        return new GitHubCodespaceRuntimeConstraintsBuilder()
                .allowedPortPrivacySettings(from.allowedPortPrivacySettings());
    }

    public GitHubCodespaceRuntimeConstraintsBuilder allowedPortPrivacySettings(final List<String> allowedPortPrivacySettings) {
        this.allowedPortPrivacySettings = allowedPortPrivacySettings;
        return this;
    }

    public GitHubCodespaceRuntimeConstraints build() {
        return new GitHubCodespaceRuntimeConstraints(allowedPortPrivacySettings);
    }
}
