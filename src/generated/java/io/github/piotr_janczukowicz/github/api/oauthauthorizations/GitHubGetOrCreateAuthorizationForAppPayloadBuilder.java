package io.github.piotr_janczukowicz.github.api.oauthauthorizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.List;

@Generated
public final class GitHubGetOrCreateAuthorizationForAppPayloadBuilder {

    private String clientSecret;
    private OptionalNull<List<String>> scopes;
    private String note;
    private String noteUrl;
    private String fingerprint;

    private GitHubGetOrCreateAuthorizationForAppPayloadBuilder() {}

    public static GitHubGetOrCreateAuthorizationForAppPayloadBuilder builder() {
        return new GitHubGetOrCreateAuthorizationForAppPayloadBuilder();
    }

    public static GitHubGetOrCreateAuthorizationForAppPayloadBuilder builder(final GitHubGetOrCreateAuthorizationForAppPayload from) {
        return new GitHubGetOrCreateAuthorizationForAppPayloadBuilder()
                .clientSecret(from.clientSecret())
                .scopes(from.scopes())
                .note(from.note())
                .noteUrl(from.noteUrl())
                .fingerprint(from.fingerprint());
    }

    public GitHubGetOrCreateAuthorizationForAppPayloadBuilder clientSecret(final String clientSecret) {
        this.clientSecret = clientSecret;
        return this;
    }

    public GitHubGetOrCreateAuthorizationForAppPayloadBuilder scopes(final OptionalNull<List<String>> scopes) {
        this.scopes = scopes;
        return this;
    }

    public GitHubGetOrCreateAuthorizationForAppPayloadBuilder note(final String note) {
        this.note = note;
        return this;
    }

    public GitHubGetOrCreateAuthorizationForAppPayloadBuilder noteUrl(final String noteUrl) {
        this.noteUrl = noteUrl;
        return this;
    }

    public GitHubGetOrCreateAuthorizationForAppPayloadBuilder fingerprint(final String fingerprint) {
        this.fingerprint = fingerprint;
        return this;
    }

    public GitHubGetOrCreateAuthorizationForAppPayload build() {
        return new GitHubGetOrCreateAuthorizationForAppPayload(clientSecret, scopes, note, noteUrl, fingerprint);
    }
}
