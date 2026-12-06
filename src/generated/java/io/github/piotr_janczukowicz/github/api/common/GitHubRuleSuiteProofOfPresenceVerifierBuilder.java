package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRuleSuiteProofOfPresenceVerifierBuilder {

    private Long id;
    private String login;
    private String type;

    private GitHubRuleSuiteProofOfPresenceVerifierBuilder() {}

    public static GitHubRuleSuiteProofOfPresenceVerifierBuilder builder() {
        return new GitHubRuleSuiteProofOfPresenceVerifierBuilder();
    }

    public static GitHubRuleSuiteProofOfPresenceVerifierBuilder builder(final GitHubRuleSuiteProofOfPresenceVerifier from) {
        return new GitHubRuleSuiteProofOfPresenceVerifierBuilder()
                .id(from.id())
                .login(from.login())
                .type(from.type());
    }

    public GitHubRuleSuiteProofOfPresenceVerifierBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubRuleSuiteProofOfPresenceVerifierBuilder login(final String login) {
        this.login = login;
        return this;
    }

    public GitHubRuleSuiteProofOfPresenceVerifierBuilder type(final String type) {
        this.type = type;
        return this;
    }

    public GitHubRuleSuiteProofOfPresenceVerifier build() {
        return new GitHubRuleSuiteProofOfPresenceVerifier(id, login, type);
    }
}
