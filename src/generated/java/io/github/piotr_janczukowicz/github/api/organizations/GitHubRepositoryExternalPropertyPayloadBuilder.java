package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubRepositoryExternalPropertyPayloadBuilder {

    private String repositoryName;
    private OptionalNull<String> value;

    private GitHubRepositoryExternalPropertyPayloadBuilder() {}

    public static GitHubRepositoryExternalPropertyPayloadBuilder builder() {
        return new GitHubRepositoryExternalPropertyPayloadBuilder();
    }

    public static GitHubRepositoryExternalPropertyPayloadBuilder builder(final GitHubRepositoryExternalPropertyPayload from) {
        return new GitHubRepositoryExternalPropertyPayloadBuilder()
                .repositoryName(from.repositoryName())
                .value(from.value());
    }

    public GitHubRepositoryExternalPropertyPayloadBuilder repositoryName(final String repositoryName) {
        this.repositoryName = repositoryName;
        return this;
    }

    public GitHubRepositoryExternalPropertyPayloadBuilder value(final OptionalNull<String> value) {
        this.value = value;
        return this;
    }

    public GitHubRepositoryExternalPropertyPayload build() {
        return new GitHubRepositoryExternalPropertyPayload(repositoryName, value);
    }
}
