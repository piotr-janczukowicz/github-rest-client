package io.github.piotr_janczukowicz.github.api.oauthauthorizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.List;

@Generated
public final class GitHubCreateAuthorizationPayloadBuilder {

    private OptionalNull<List<String>> scopes;
    private String note;
    private String noteUrl;
    private String clientId;
    private String clientSecret;
    private String fingerprint;

    private GitHubCreateAuthorizationPayloadBuilder() {}

    public static GitHubCreateAuthorizationPayloadBuilder builder() {
        return new GitHubCreateAuthorizationPayloadBuilder();
    }

    public static GitHubCreateAuthorizationPayloadBuilder builder(final GitHubCreateAuthorizationPayload from) {
        return new GitHubCreateAuthorizationPayloadBuilder()
                .scopes(from.scopes())
                .note(from.note())
                .noteUrl(from.noteUrl())
                .clientId(from.clientId())
                .clientSecret(from.clientSecret())
                .fingerprint(from.fingerprint());
    }

    public GitHubCreateAuthorizationPayloadBuilder scopes(final OptionalNull<List<String>> scopes) {
        this.scopes = scopes;
        return this;
    }

    public GitHubCreateAuthorizationPayloadBuilder note(final String note) {
        this.note = note;
        return this;
    }

    public GitHubCreateAuthorizationPayloadBuilder noteUrl(final String noteUrl) {
        this.noteUrl = noteUrl;
        return this;
    }

    public GitHubCreateAuthorizationPayloadBuilder clientId(final String clientId) {
        this.clientId = clientId;
        return this;
    }

    public GitHubCreateAuthorizationPayloadBuilder clientSecret(final String clientSecret) {
        this.clientSecret = clientSecret;
        return this;
    }

    public GitHubCreateAuthorizationPayloadBuilder fingerprint(final String fingerprint) {
        this.fingerprint = fingerprint;
        return this;
    }

    public GitHubCreateAuthorizationPayload build() {
        return new GitHubCreateAuthorizationPayload(scopes, note, noteUrl, clientId, clientSecret, fingerprint);
    }
}
