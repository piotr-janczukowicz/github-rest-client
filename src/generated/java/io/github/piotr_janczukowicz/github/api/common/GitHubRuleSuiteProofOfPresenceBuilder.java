package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubRuleSuiteProofOfPresenceBuilder {

    private String state;
    private String code;
    private String baseSha;
    private String headSha;
    private String requiredLevel;
    private String verifiedLevel;
    private Instant verifiedAt;
    private GitHubRuleSuiteProofOfPresenceVerifier verifier;

    private GitHubRuleSuiteProofOfPresenceBuilder() {}

    public static GitHubRuleSuiteProofOfPresenceBuilder builder() {
        return new GitHubRuleSuiteProofOfPresenceBuilder();
    }

    public static GitHubRuleSuiteProofOfPresenceBuilder builder(final GitHubRuleSuiteProofOfPresence from) {
        return new GitHubRuleSuiteProofOfPresenceBuilder()
                .state(from.state())
                .code(from.code())
                .baseSha(from.baseSha())
                .headSha(from.headSha())
                .requiredLevel(from.requiredLevel())
                .verifiedLevel(from.verifiedLevel())
                .verifiedAt(from.verifiedAt())
                .verifier(from.verifier());
    }

    public GitHubRuleSuiteProofOfPresenceBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitHubRuleSuiteProofOfPresenceBuilder code(final String code) {
        this.code = code;
        return this;
    }

    public GitHubRuleSuiteProofOfPresenceBuilder baseSha(final String baseSha) {
        this.baseSha = baseSha;
        return this;
    }

    public GitHubRuleSuiteProofOfPresenceBuilder headSha(final String headSha) {
        this.headSha = headSha;
        return this;
    }

    public GitHubRuleSuiteProofOfPresenceBuilder requiredLevel(final String requiredLevel) {
        this.requiredLevel = requiredLevel;
        return this;
    }

    public GitHubRuleSuiteProofOfPresenceBuilder verifiedLevel(final String verifiedLevel) {
        this.verifiedLevel = verifiedLevel;
        return this;
    }

    public GitHubRuleSuiteProofOfPresenceBuilder verifiedAt(final Instant verifiedAt) {
        this.verifiedAt = verifiedAt;
        return this;
    }

    public GitHubRuleSuiteProofOfPresenceBuilder verifier(final GitHubRuleSuiteProofOfPresenceVerifier verifier) {
        this.verifier = verifier;
        return this;
    }

    public GitHubRuleSuiteProofOfPresence build() {
        return new GitHubRuleSuiteProofOfPresence(state, code, baseSha, headSha, requiredLevel, verifiedLevel, verifiedAt, verifier);
    }
}
