package io.github.piotr_janczukowicz.github.api.oauthauthorizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.List;

@Generated
public final class GitHubGetOrCreateAuthorizationForAppAndFingerprintPayloadBuilder {

    private String clientSecret;
    private OptionalNull<List<String>> scopes;
    private String note;
    private String noteUrl;

    private GitHubGetOrCreateAuthorizationForAppAndFingerprintPayloadBuilder() {}

    public static GitHubGetOrCreateAuthorizationForAppAndFingerprintPayloadBuilder builder() {
        return new GitHubGetOrCreateAuthorizationForAppAndFingerprintPayloadBuilder();
    }

    public static GitHubGetOrCreateAuthorizationForAppAndFingerprintPayloadBuilder builder(final GitHubGetOrCreateAuthorizationForAppAndFingerprintPayload from) {
        return new GitHubGetOrCreateAuthorizationForAppAndFingerprintPayloadBuilder()
                .clientSecret(from.clientSecret())
                .scopes(from.scopes())
                .note(from.note())
                .noteUrl(from.noteUrl());
    }

    public GitHubGetOrCreateAuthorizationForAppAndFingerprintPayloadBuilder clientSecret(final String clientSecret) {
        this.clientSecret = clientSecret;
        return this;
    }

    public GitHubGetOrCreateAuthorizationForAppAndFingerprintPayloadBuilder scopes(final OptionalNull<List<String>> scopes) {
        this.scopes = scopes;
        return this;
    }

    public GitHubGetOrCreateAuthorizationForAppAndFingerprintPayloadBuilder note(final String note) {
        this.note = note;
        return this;
    }

    public GitHubGetOrCreateAuthorizationForAppAndFingerprintPayloadBuilder noteUrl(final String noteUrl) {
        this.noteUrl = noteUrl;
        return this;
    }

    public GitHubGetOrCreateAuthorizationForAppAndFingerprintPayload build() {
        return new GitHubGetOrCreateAuthorizationForAppAndFingerprintPayload(clientSecret, scopes, note, noteUrl);
    }
}
