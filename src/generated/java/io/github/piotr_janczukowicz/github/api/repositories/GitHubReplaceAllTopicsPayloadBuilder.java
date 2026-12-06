package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubReplaceAllTopicsPayloadBuilder {

    private List<String> names;

    private GitHubReplaceAllTopicsPayloadBuilder() {}

    public static GitHubReplaceAllTopicsPayloadBuilder builder() {
        return new GitHubReplaceAllTopicsPayloadBuilder();
    }

    public static GitHubReplaceAllTopicsPayloadBuilder builder(final GitHubReplaceAllTopicsPayload from) {
        return new GitHubReplaceAllTopicsPayloadBuilder()
                .names(from.names());
    }

    public GitHubReplaceAllTopicsPayloadBuilder names(final List<String> names) {
        this.names = names;
        return this;
    }

    public GitHubReplaceAllTopicsPayload build() {
        return new GitHubReplaceAllTopicsPayload(names);
    }
}
