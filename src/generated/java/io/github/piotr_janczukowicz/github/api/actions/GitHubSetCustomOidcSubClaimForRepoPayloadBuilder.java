package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubSetCustomOidcSubClaimForRepoPayloadBuilder {

    private boolean useDefault;
    private List<String> includeClaimKeys;
    private Boolean useImmutableSubject;

    private GitHubSetCustomOidcSubClaimForRepoPayloadBuilder() {}

    public static GitHubSetCustomOidcSubClaimForRepoPayloadBuilder builder() {
        return new GitHubSetCustomOidcSubClaimForRepoPayloadBuilder();
    }

    public static GitHubSetCustomOidcSubClaimForRepoPayloadBuilder builder(final GitHubSetCustomOidcSubClaimForRepoPayload from) {
        return new GitHubSetCustomOidcSubClaimForRepoPayloadBuilder()
                .useDefault(from.useDefault())
                .includeClaimKeys(from.includeClaimKeys())
                .useImmutableSubject(from.useImmutableSubject());
    }

    public GitHubSetCustomOidcSubClaimForRepoPayloadBuilder useDefault(final boolean useDefault) {
        this.useDefault = useDefault;
        return this;
    }

    public GitHubSetCustomOidcSubClaimForRepoPayloadBuilder includeClaimKeys(final List<String> includeClaimKeys) {
        this.includeClaimKeys = includeClaimKeys;
        return this;
    }

    public GitHubSetCustomOidcSubClaimForRepoPayloadBuilder useImmutableSubject(final Boolean useImmutableSubject) {
        this.useImmutableSubject = useImmutableSubject;
        return this;
    }

    public GitHubSetCustomOidcSubClaimForRepoPayload build() {
        return new GitHubSetCustomOidcSubClaimForRepoPayload(useDefault, includeClaimKeys, useImmutableSubject);
    }
}
