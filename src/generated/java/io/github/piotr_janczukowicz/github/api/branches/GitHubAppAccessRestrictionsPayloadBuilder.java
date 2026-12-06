package io.github.piotr_janczukowicz.github.api.branches;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAppAccessRestrictionsPayloadBuilder {

    private List<String> apps;

    private GitHubAppAccessRestrictionsPayloadBuilder() {}

    public static GitHubAppAccessRestrictionsPayloadBuilder builder() {
        return new GitHubAppAccessRestrictionsPayloadBuilder();
    }

    public static GitHubAppAccessRestrictionsPayloadBuilder builder(final GitHubAppAccessRestrictionsPayload from) {
        return new GitHubAppAccessRestrictionsPayloadBuilder()
                .apps(from.apps());
    }

    public GitHubAppAccessRestrictionsPayloadBuilder apps(final List<String> apps) {
        this.apps = apps;
        return this;
    }

    public GitHubAppAccessRestrictionsPayload build() {
        return new GitHubAppAccessRestrictionsPayload(apps);
    }
}
