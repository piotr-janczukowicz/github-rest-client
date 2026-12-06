package io.github.piotr_janczukowicz.github.api.credentials;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRevokeCredentialsPayloadBuilder {

    private List<String> credentials;

    private GitHubRevokeCredentialsPayloadBuilder() {}

    public static GitHubRevokeCredentialsPayloadBuilder builder() {
        return new GitHubRevokeCredentialsPayloadBuilder();
    }

    public static GitHubRevokeCredentialsPayloadBuilder builder(final GitHubRevokeCredentialsPayload from) {
        return new GitHubRevokeCredentialsPayloadBuilder()
                .credentials(from.credentials());
    }

    public GitHubRevokeCredentialsPayloadBuilder credentials(final List<String> credentials) {
        this.credentials = credentials;
        return this;
    }

    public GitHubRevokeCredentialsPayload build() {
        return new GitHubRevokeCredentialsPayload(credentials);
    }
}
