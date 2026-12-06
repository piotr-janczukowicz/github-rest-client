package io.github.piotr_janczukowicz.github.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubGpgKeyBuilder {

    private long id;
    private String name;
    private Long primaryKeyId;
    private String keyId;
    private String publicKey;
    private List<GitHubGpgKeyEmail> emails;
    private List<GitHubGpgKeySubkey> subkeys;
    private boolean canSign;
    private boolean canEncryptComms;
    private boolean canEncryptStorage;
    private boolean canCertify;
    private Instant createdAt;
    private Instant expiresAt;
    private boolean revoked;
    private String rawKey;

    private GitHubGpgKeyBuilder() {}

    public static GitHubGpgKeyBuilder builder() {
        return new GitHubGpgKeyBuilder();
    }

    public static GitHubGpgKeyBuilder builder(final GitHubGpgKey from) {
        return new GitHubGpgKeyBuilder()
                .id(from.id())
                .name(from.name())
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
                .revoked(from.revoked())
                .rawKey(from.rawKey());
    }

    public GitHubGpgKeyBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubGpgKeyBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubGpgKeyBuilder primaryKeyId(final Long primaryKeyId) {
        this.primaryKeyId = primaryKeyId;
        return this;
    }

    public GitHubGpgKeyBuilder keyId(final String keyId) {
        this.keyId = keyId;
        return this;
    }

    public GitHubGpgKeyBuilder publicKey(final String publicKey) {
        this.publicKey = publicKey;
        return this;
    }

    public GitHubGpgKeyBuilder emails(final List<GitHubGpgKeyEmail> emails) {
        this.emails = emails;
        return this;
    }

    public GitHubGpgKeyBuilder subkeys(final List<GitHubGpgKeySubkey> subkeys) {
        this.subkeys = subkeys;
        return this;
    }

    public GitHubGpgKeyBuilder canSign(final boolean canSign) {
        this.canSign = canSign;
        return this;
    }

    public GitHubGpgKeyBuilder canEncryptComms(final boolean canEncryptComms) {
        this.canEncryptComms = canEncryptComms;
        return this;
    }

    public GitHubGpgKeyBuilder canEncryptStorage(final boolean canEncryptStorage) {
        this.canEncryptStorage = canEncryptStorage;
        return this;
    }

    public GitHubGpgKeyBuilder canCertify(final boolean canCertify) {
        this.canCertify = canCertify;
        return this;
    }

    public GitHubGpgKeyBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubGpgKeyBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitHubGpgKeyBuilder revoked(final boolean revoked) {
        this.revoked = revoked;
        return this;
    }

    public GitHubGpgKeyBuilder rawKey(final String rawKey) {
        this.rawKey = rawKey;
        return this;
    }

    public GitHubGpgKey build() {
        return new GitHubGpgKey(id, name, primaryKeyId, keyId, publicKey, emails, subkeys, canSign, canEncryptComms, canEncryptStorage, canCertify, createdAt, expiresAt, revoked, rawKey);
    }
}
