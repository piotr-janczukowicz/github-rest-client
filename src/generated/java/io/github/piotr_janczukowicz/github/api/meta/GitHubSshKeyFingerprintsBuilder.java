package io.github.piotr_janczukowicz.github.api.meta;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSshKeyFingerprintsBuilder {

    private String sha256Rsa;
    private String sha256Dsa;
    private String sha256Ecdsa;
    private String sha256Ed25519;

    private GitHubSshKeyFingerprintsBuilder() {}

    public static GitHubSshKeyFingerprintsBuilder builder() {
        return new GitHubSshKeyFingerprintsBuilder();
    }

    public static GitHubSshKeyFingerprintsBuilder builder(final GitHubSshKeyFingerprints from) {
        return new GitHubSshKeyFingerprintsBuilder()
                .sha256Rsa(from.sha256Rsa())
                .sha256Dsa(from.sha256Dsa())
                .sha256Ecdsa(from.sha256Ecdsa())
                .sha256Ed25519(from.sha256Ed25519());
    }

    public GitHubSshKeyFingerprintsBuilder sha256Rsa(final String sha256Rsa) {
        this.sha256Rsa = sha256Rsa;
        return this;
    }

    public GitHubSshKeyFingerprintsBuilder sha256Dsa(final String sha256Dsa) {
        this.sha256Dsa = sha256Dsa;
        return this;
    }

    public GitHubSshKeyFingerprintsBuilder sha256Ecdsa(final String sha256Ecdsa) {
        this.sha256Ecdsa = sha256Ecdsa;
        return this;
    }

    public GitHubSshKeyFingerprintsBuilder sha256Ed25519(final String sha256Ed25519) {
        this.sha256Ed25519 = sha256Ed25519;
        return this;
    }

    public GitHubSshKeyFingerprints build() {
        return new GitHubSshKeyFingerprints(sha256Rsa, sha256Dsa, sha256Ecdsa, sha256Ed25519);
    }
}
