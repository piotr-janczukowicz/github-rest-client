package io.github.piotr_janczukowicz.github.api.oauthauthorizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.List;

@Generated
public final class GitHubUpdateAuthorizationPayloadBuilder {

    private OptionalNull<List<String>> scopes;
    private List<String> addScopes;
    private List<String> removeScopes;
    private String note;
    private String noteUrl;
    private String fingerprint;

    private GitHubUpdateAuthorizationPayloadBuilder() {}

    public static GitHubUpdateAuthorizationPayloadBuilder builder() {
        return new GitHubUpdateAuthorizationPayloadBuilder();
    }

    public static GitHubUpdateAuthorizationPayloadBuilder builder(final GitHubUpdateAuthorizationPayload from) {
        return new GitHubUpdateAuthorizationPayloadBuilder()
                .scopes(from.scopes())
                .addScopes(from.addScopes())
                .removeScopes(from.removeScopes())
                .note(from.note())
                .noteUrl(from.noteUrl())
                .fingerprint(from.fingerprint());
    }

    public GitHubUpdateAuthorizationPayloadBuilder scopes(final OptionalNull<List<String>> scopes) {
        this.scopes = scopes;
        return this;
    }

    public GitHubUpdateAuthorizationPayloadBuilder addScopes(final List<String> addScopes) {
        this.addScopes = addScopes;
        return this;
    }

    public GitHubUpdateAuthorizationPayloadBuilder removeScopes(final List<String> removeScopes) {
        this.removeScopes = removeScopes;
        return this;
    }

    public GitHubUpdateAuthorizationPayloadBuilder note(final String note) {
        this.note = note;
        return this;
    }

    public GitHubUpdateAuthorizationPayloadBuilder noteUrl(final String noteUrl) {
        this.noteUrl = noteUrl;
        return this;
    }

    public GitHubUpdateAuthorizationPayloadBuilder fingerprint(final String fingerprint) {
        this.fingerprint = fingerprint;
        return this;
    }

    public GitHubUpdateAuthorizationPayload build() {
        return new GitHubUpdateAuthorizationPayload(scopes, addScopes, removeScopes, note, noteUrl, fingerprint);
    }
}
