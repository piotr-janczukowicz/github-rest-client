package io.github.piotr_janczukowicz.github.api.users;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubGpgKeySubkey(
        @Nullable Long id,
        @Nullable Long primaryKeyId,
        @Nullable String keyId,
        @Nullable String publicKey,
        @Nullable List<GitHubGpgKeyEmail> emails,
        @Nullable List<GitHubGpgKeySubkey> subkeys,
        @Nullable Boolean canSign,
        @Nullable Boolean canEncryptComms,
        @Nullable Boolean canEncryptStorage,
        @Nullable Boolean canCertify,

        @Nullable Instant createdAt,
        @Nullable Instant expiresAt,
        @Nullable String rawKey,
        @Nullable Boolean revoked) {}
