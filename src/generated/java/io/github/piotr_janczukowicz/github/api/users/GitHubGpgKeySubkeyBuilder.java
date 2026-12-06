package io.github.piotr_janczukowicz.github.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubGpgKeySubkeyBuilder {

    private Long id;
    private Long primaryKeyId;
    private String keyId;
    private String publicKey;
    private List<GitHubGpgKeyEmail> emails;
    private List<GitHubGpgKeySubkey> subkeys;
    private Boolean canSign;
    private Boolean canEncryptComms;
    private Boolean canEncryptStorage;
    private Boolean canCertify;
    private Instant createdAt;
    private Instant expiresAt;
    private String rawKey;
    private Boolean revoked;

    private GitHubGpgKeySubkeyBuilder() {}

    public static GitHubGpgKeySubkeyBuilder builder() {
        return new GitHubGpgKeySubkeyBuilder();
    }

    public static GitHubGpgKeySubkeyBuilder builder(final GitHubGpgKeySubkey from) {
        return new GitHubGpgKeySubkeyBuilder()
                .id(from.id())
                .primaryKeyId(from.primaryKeyId())
                .keyId(from.keyId())
                .publicKey(from.publicKey())
                .emails(from.emails())
                .subkeys(from.subkeys())
                .canSign(from.canSign())
                .canEncryptComms(from.canEncryptComms())
                .canEncryptStorage(from.canEncryptStorage())
                .canCertify(from.canCertify())
                .createdAt(from.createdAt())
                .expiresAt(from.expiresAt())
                .rawKey(from.rawKey())
                .revoked(from.revoked());
    }

    public GitHubGpgKeySubkeyBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubGpgKeySubkeyBuilder primaryKeyId(final Long primaryKeyId) {
        this.primaryKeyId = primaryKeyId;
        return this;
    }

    public GitHubGpgKeySubkeyBuilder keyId(final String keyId) {
        this.keyId = keyId;
        return this;
    }

    public GitHubGpgKeySubkeyBuilder publicKey(final String publicKey) {
        this.publicKey = publicKey;
        return this;
    }

    public GitHubGpgKeySubkeyBuilder emails(final List<GitHubGpgKeyEmail> emails) {
        this.emails = emails;
        return this;
    }

    public GitHubGpgKeySubkeyBuilder subkeys(final List<GitHubGpgKeySubkey> subkeys) {
        this.subkeys = subkeys;
        return this;
    }

    public GitHubGpgKeySubkeyBuilder canSign(final Boolean canSign) {
        this.canSign = canSign;
        return this;
    }

    public GitHubGpgKeySubkeyBuilder canEncryptComms(final Boolean canEncryptComms) {
        this.canEncryptComms = canEncryptComms;
        return this;
    }

    public GitHubGpgKeySubkeyBuilder canEncryptStorage(final Boolean canEncryptStorage) {
        this.canEncryptStorage = canEncryptStorage;
        return this;
    }

    public GitHubGpgKeySubkeyBuilder canCertify(final Boolean canCertify) {
        this.canCertify = canCertify;
        return this;
    }

    public GitHubGpgKeySubkeyBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubGpgKeySubkeyBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitHubGpgKeySubkeyBuilder rawKey(final String rawKey) {
        this.rawKey = rawKey;
        return this;
    }

    public GitHubGpgKeySubkeyBuilder revoked(final Boolean revoked) {
        this.revoked = revoked;
        return this;
    }

    public GitHubGpgKeySubkey build() {
        return new GitHubGpgKeySubkey(id, primaryKeyId, keyId, publicKey, emails, subkeys, canSign, canEncryptComms, canEncryptStorage, canCertify, createdAt, expiresAt, rawKey, revoked);
    }
}
