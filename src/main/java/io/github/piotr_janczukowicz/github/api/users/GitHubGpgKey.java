package io.github.piotr_janczukowicz.github.api.users;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubGpgKey(
        long id,
        @Nullable String name,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Long primaryKeyId,
        String keyId,
        String publicKey,
        List<GitHubGpgKeyEmail> emails,
        List<GitHubGpgKeySubkey> subkeys,
        boolean canSign,
        boolean canEncryptComms,
        boolean canEncryptStorage,
        boolean canCertify,
        Instant createdAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant expiresAt,
        boolean revoked,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String rawKey) {
    public GitHubGpgKey {
        requireNonNull(keyId, "keyId");
        requireNonNull(publicKey, "publicKey");
        requireNonNull(emails, "emails");
        requireNonNull(subkeys, "subkeys");
        requireNonNull(createdAt, "createdAt");
    }
}
