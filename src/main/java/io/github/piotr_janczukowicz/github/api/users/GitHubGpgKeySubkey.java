package io.github.piotr_janczukowicz.github.api.users;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubGpgKeySubkey(
        @Nullable Long id,
        @Nullable Long primaryKeyId,
        @Nullable String keyId,
        @Nullable String publicKey,
        @Nullable List<GitHubGpgKeyEmail> emails,
        @Nullable List<Object> subkeys,
        @Nullable Boolean canSign,
        @Nullable Boolean canEncryptComms,
        @Nullable Boolean canEncryptStorage,
        @Nullable Boolean canCertify,

        @Nullable Instant createdAt,

        @Nullable Instant expiresAt,

        @Nullable String rawKey,
        @Nullable Boolean revoked) {}
